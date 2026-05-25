package app.rmpapiservice.infrastructure.ws

import app.rmpapiservice.data.redis.RedisKeyProperties
import com.fasterxml.jackson.databind.ObjectMapper
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.redis.connection.Message
import org.springframework.data.redis.connection.MessageListener
import org.springframework.data.redis.connection.RedisConnectionFactory
import org.springframework.data.redis.listener.PatternTopic
import org.springframework.data.redis.listener.RedisMessageListenerContainer
import org.springframework.stereotype.Component

/**
 * Подписка на рыночные обновления через Redis Pub/Sub.
 *
 * Ожидаемый формат сообщения: JSON-строка (как минимум ticker+price+ts).
 * Парсер/дата-пайплайн публикует в канал `rmp.redis.channels.marketUpdates`.
 */
@Component
class MarketUpdatesSubscriber(
    private val ws: MarketWebsocketHandler,
    private val objectMapper: ObjectMapper
) : MessageListener {
    override fun onMessage(message: Message, pattern: ByteArray?) {
        val body = message.body.toString(Charsets.UTF_8)
        val json = runCatching { objectMapper.readTree(body); body }.getOrElse { return }
        ws.broadcastJson(json)
    }
}

@Configuration
class RedisPubSubConfig {
    @Bean
    fun redisMessageListenerContainer(
        connectionFactory: RedisConnectionFactory,
        props: RedisKeyProperties,
        subscriber: MarketUpdatesSubscriber
    ): RedisMessageListenerContainer {
        return RedisMessageListenerContainer().apply {
            setConnectionFactory(connectionFactory)
            addMessageListener(subscriber, PatternTopic(props.channels.marketUpdates))
        }
    }
}

