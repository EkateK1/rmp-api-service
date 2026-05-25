package app.rmpapiservice.api

import app.rmpapiservice.application.MarketService
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.Instant

@RestController
@RequestMapping("/api/market")
class MarketController(private val market: MarketService) {
    @GetMapping("/instruments")
    fun instruments() = market.listInstruments()

    @GetMapping("/prices/latest")
    fun latest(@RequestParam tickers: List<String>) = market.getLatestPrices(tickers)

    @GetMapping("/prices/history")
    fun history(
        @RequestParam ticker: String,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) from: Instant,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) to: Instant,
        @RequestParam(defaultValue = "500") limit: Int
    ) = market.getHistory(ticker, from, to, limit)
}

