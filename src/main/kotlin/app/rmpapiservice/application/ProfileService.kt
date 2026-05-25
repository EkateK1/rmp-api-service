package app.rmpapiservice.application

import app.rmpapiservice.data.jpa.BalanceRepository
import app.rmpapiservice.data.jpa.ProfileRepository
import app.rmpapiservice.data.jpa.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class ProfileService(
    private val users: UserRepository,
    private val profiles: ProfileRepository,
    private val balances: BalanceRepository
) {
    data class ProfileView(
        val userId: UUID,
        val email: String,
        val firstName: String?,
        val lastName: String?,
        val balanceCurrency: String,
        val balanceAmount: java.math.BigDecimal
    )

    @Transactional(readOnly = true)
    fun getProfile(userId: UUID): ProfileView {
        val user = users.findById(userId).orElseThrow { error("User not found") }
        val profile = profiles.findById(userId).orElse(null)
        val balance = balances.findById(userId).orElseThrow { error("Balance not found") }
        return ProfileView(
            userId = userId,
            email = user.email,
            firstName = profile?.firstName,
            lastName = profile?.lastName,
            balanceCurrency = balance.currency,
            balanceAmount = balance.amount
        )
    }

    @Transactional
    fun updateProfile(userId: UUID, firstName: String?, lastName: String?) {
        val profile = profiles.findById(userId).orElseThrow { error("Profile not found") }
        profile.firstName = firstName
        profile.lastName = lastName
        profiles.save(profile)
    }
}

