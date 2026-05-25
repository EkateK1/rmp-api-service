package app.rmpapiservice.infrastructure.config

import app.rmpapiservice.data.redis.RedisKeyProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@EnableConfigurationProperties(
    RedisKeyProperties::class,
    SecurityProperties::class,
    TradingProperties::class,
    WebsocketProperties::class
)
class PropertiesConfig

