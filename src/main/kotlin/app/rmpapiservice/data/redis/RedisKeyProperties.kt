package app.rmpapiservice.data.redis

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "rmp.redis")
data class RedisKeyProperties(
    val keyPrefix: String = "rmp",
    val channels: Channels = Channels()
) {
    data class Channels(
        val marketUpdates: String = "rmp:market_updates"
    )
}

