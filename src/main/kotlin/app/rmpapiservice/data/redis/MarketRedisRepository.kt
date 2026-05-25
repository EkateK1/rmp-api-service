package app.rmpapiservice.data.redis

import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Repository
import java.time.Duration

@Repository
class MarketRedisRepository(
    private val redis: StringRedisTemplate,
    private val props: RedisKeyProperties
) {
    private val keys = RedisKeys(props)

    fun getLatestPrice(ticker: String): String? =
        redis.opsForValue().get(keys.latestPriceKey(ticker))

    fun setLatestPrice(ticker: String, price: String, ttl: Duration? = null) {
        val key = keys.latestPriceKey(ticker)
        if (ttl == null) redis.opsForValue().set(key, price) else redis.opsForValue().set(key, price, ttl)
    }
}

