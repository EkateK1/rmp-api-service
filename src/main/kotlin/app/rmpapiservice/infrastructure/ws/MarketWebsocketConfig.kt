package app.rmpapiservice.infrastructure.ws

import app.rmpapiservice.infrastructure.config.WebsocketProperties
import org.springframework.context.annotation.Configuration
import org.springframework.web.socket.config.annotation.EnableWebSocket
import org.springframework.web.socket.config.annotation.WebSocketConfigurer
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry

@Configuration
@EnableWebSocket
class MarketWebsocketConfig(
    private val props: WebsocketProperties,
    private val handler: MarketWebsocketHandler
) : WebSocketConfigurer {
    override fun registerWebSocketHandlers(registry: WebSocketHandlerRegistry) {
        registry.addHandler(handler, props.marketPath).setAllowedOrigins("*")
    }
}

