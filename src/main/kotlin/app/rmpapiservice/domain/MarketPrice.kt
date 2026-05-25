package app.rmpapiservice.domain

import java.math.BigDecimal
import java.time.Instant

data class MarketPrice(
    val ticker: String,
    val price: BigDecimal,
    val at: Instant
)

