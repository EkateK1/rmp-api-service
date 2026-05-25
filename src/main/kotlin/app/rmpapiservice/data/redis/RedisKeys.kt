package app.rmpapiservice.data.redis

class RedisKeys(private val props: RedisKeyProperties) {
    fun latestPriceKey(ticker: String): String = "${props.keyPrefix}:latest_price:$ticker"
    fun marketSnapshotKey(): String = "${props.keyPrefix}:market_snapshot"
}

