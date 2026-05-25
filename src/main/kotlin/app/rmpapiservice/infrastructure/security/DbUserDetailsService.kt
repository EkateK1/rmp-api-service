package app.rmpapiservice.infrastructure.security

import app.rmpapiservice.data.jpa.UserRepository
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class DbUserDetailsService(private val users: UserRepository) : UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails {
        val u = users.findByEmail(username).orElseThrow { UsernameNotFoundException("User not found") }
        return User(u.email, u.passwordHash, listOf(SimpleGrantedAuthority("USER")))
    }
}

