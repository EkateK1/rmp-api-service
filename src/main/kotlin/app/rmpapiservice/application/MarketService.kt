package app.rmpapiservice.application

import app.rmpapiservice.data.jpa.InstrumentRepository
import app.rmpapiservice.data.jpa.PriceHistoryRepository
import app.rmpapiservice.data.redis.MarketRedisRepository
import app.rmpapiservice.domain.MarketPrice
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

@Service
class MarketService(
    private val instruments: InstrumentRepository,
    private val priceHistory: PriceHistoryRepository,
    private val marketRedis: MarketRedisRepository
) {
    data class InstrumentView(val ticker: String, val name: String, val currency: String, val latestPrice: BigDecimal?)

    fun listInstruments(): List<InstrumentView> =
        instruments.findAll().map {
            val latest = marketRedis.getLatestPrice(it.ticker)?.let(::BigDecimal)
            InstrumentView(it.ticker, it.name, it.currency, latest)
        }

    fun getLatestPrices(tickers: List<String>): List<MarketPrice> {
        val at = Instant.now()
        return tickers.mapNotNull { t ->
            val p = marketRedis.getLatestPrice(t)?.let(::BigDecimal) ?: return@mapNotNull null
            MarketPrice(ticker = t, price = p, at = at)
        }
    }

    fun getHistory(ticker: String, from: Instant, to: Instant, limit: Int): List<MarketPrice> {
        val instrument = instruments.findByTicker(ticker).orElseThrow { error("Instrument not found") }
        return getHistoryById(instrument.id, instrument.ticker, from, to, limit)
    }

    private fun getHistoryById(instrumentId: UUID, ticker: String, from: Instant, to: Instant, limit: Int): List<MarketPrice> {
        val rows = priceHistory.findAllByIdInstrumentIdAndIdTsBetweenOrderByIdTsAsc(
            instrumentId,
            from,
            to,
            PageRequest.of(0, limit.coerceIn(1, 5000))
        )
        return rows.map { MarketPrice(ticker = ticker, price = it.price, at = it.id.ts) }
    }
}

