package app.rmpapiservice.infrastructure.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.math.BigDecimal

@ConfigurationProperties(prefix = "rmp.trading")
data class TradingProperties(
    val startBalanceCurrency: String = "USD",
    val startBalanceAmount: BigDecimal = BigDecimal("100000")
)

