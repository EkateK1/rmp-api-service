package app.rmpapiservice.api

import app.rmpapiservice.application.TradeService
import app.rmpapiservice.infrastructure.security.currentUserId
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.math.BigDecimal

@RestController
@RequestMapping("/api/trades")
@Validated
class TradeController(private val trades: TradeService) {
    data class TradeRequest(
        @field:NotBlank val ticker: String,
        @field:DecimalMin("0.00000001") val quantity: BigDecimal
    )

    @PostMapping("/buy")
    fun buy(@RequestBody req: TradeRequest) = trades.buy(currentUserId(), req.ticker, req.quantity)

    @PostMapping("/sell")
    fun sell(@RequestBody req: TradeRequest) = trades.sell(currentUserId(), req.ticker, req.quantity)

    @GetMapping("/history")
    fun history(@RequestParam(defaultValue = "50") limit: Int) = trades.history(currentUserId(), limit)
}

