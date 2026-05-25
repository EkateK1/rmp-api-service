package app.rmpapiservice.infrastructure.security

import app.rmpapiservice.infrastructure.config.SecurityProperties
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.time.Instant
import java.util.Date
import java.util.UUID

@Service
class JwtService(private val props: SecurityProperties) {
    private val key = Keys.hmacShaKeyFor(props.jwtSecret.toByteArray(StandardCharsets.UTF_8))

    fun issueToken(userId: UUID, email: String): String {
        val now = Instant.now()
        val exp = now.plusSeconds(props.jwtTtlSeconds)
        return Jwts.builder()
            .issuer(props.jwtIssuer)
            .subject(userId.toString())
            .claim("email", email)
            .issuedAt(Date.from(now))
            .expiration(Date.from(exp))
            .signWith(key)
            .compact()
    }

    fun parseUserId(token: String): UUID? =
        runCatching {
            val claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).payload
            UUID.fromString(claims.subject)
        }.getOrNull()
}

