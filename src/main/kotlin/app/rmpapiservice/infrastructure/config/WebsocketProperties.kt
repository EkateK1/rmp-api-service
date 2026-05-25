package app.rmpapiservice.infrastructure.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "rmp.websocket")
data class WebsocketProperties(
    val marketPath: String = "/ws/market"
)

