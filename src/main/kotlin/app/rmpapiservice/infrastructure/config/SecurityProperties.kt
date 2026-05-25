package app.rmpapiservice.infrastructure.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "rmp.security")
data class SecurityProperties(
    val jwtSecret: String,
    val jwtIssuer: String = "rmp-api-service",
    val jwtTtlSeconds: Long = 3600
)

