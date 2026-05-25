package app.rmpapiservice.application

import app.rmpapiservice.data.jpa.BalanceEntity
import app.rmpapiservice.data.jpa.BalanceRepository
import app.rmpapiservice.data.jpa.ProfileEntity
import app.rmpapiservice.data.jpa.ProfileRepository
import app.rmpapiservice.data.jpa.UserEntity
import app.rmpapiservice.data.jpa.UserRepository
import app.rmpapiservice.infrastructure.config.TradingProperties
import app.rmpapiservice.infrastructure.security.JwtService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class AuthService(
    private val users: UserRepository,
    private val profiles: ProfileRepository,
    private val balances: BalanceRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwt: JwtService,
    private val trading: TradingProperties
) {
    data class AuthResult(val token: String)

    @Transactional
    fun register(email: String, password: String, firstName: String?, lastName: String?): AuthResult {
        if (users.existsByEmail(email)) error("Email already registered")
        val id = UUID.randomUUID()
        val passwordHash = passwordEncoder.encode(password) ?: error("Failed to hash password")
        users.save(UserEntity(id = id, email = email, passwordHash = passwordHash))
        profiles.save(ProfileEntity(userId = id, firstName = firstName, lastName = lastName))
        balances.save(
            BalanceEntity(
                userId = id,
                currency = trading.startBalanceCurrency,
                amount = trading.startBalanceAmount
            )
        )
        return AuthResult(jwt.issueToken(id, email))
    }

    fun login(email: String, password: String): AuthResult {
        val user = users.findByEmail(email).orElseThrow { error("Invalid credentials") }
        if (!passwordEncoder.matches(password, user.passwordHash)) error("Invalid credentials")
        return AuthResult(jwt.issueToken(user.id, user.email))
    }
}
