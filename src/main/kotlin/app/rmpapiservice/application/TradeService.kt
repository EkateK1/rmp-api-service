package app.rmpapiservice.application

import app.rmpapiservice.data.jpa.BalanceRepository
import app.rmpapiservice.data.jpa.InstrumentRepository
import app.rmpapiservice.data.jpa.PortfolioEntity
import app.rmpapiservice.data.jpa.PortfolioPositionEntity
import app.rmpapiservice.data.jpa.PortfolioPositionId
import app.rmpapiservice.data.jpa.PortfolioPositionRepository
import app.rmpapiservice.data.jpa.PortfolioRepository
import app.rmpapiservice.data.jpa.TransactionEntity
import app.rmpapiservice.data.jpa.TransactionRepository
import app.rmpapiservice.data.redis.MarketRedisRepository
import app.rmpapiservice.domain.OperationSide
import org.springframework.data.domain.PageRequest
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

@Service
class TradeService(
    private val balances: BalanceRepository,
    private val instruments: InstrumentRepository,
    private val portfolios: PortfolioRepository,
    private val positions: PortfolioPositionRepository,
    private val transactions: TransactionRepository,
    private val marketRedis: MarketRedisRepository
) {
    data class TradeResult(
        val transactionId: UUID,
        val side: OperationSide,
        val ticker: String,
        val price: BigDecimal,
        val quantity: BigDecimal,
        val total: BigDecimal,
        val createdAt: Instant
    )

    @Transactional
    fun buy(userId: UUID, ticker: String, quantity: BigDecimal): TradeResult =
        execute(userId, ticker, quantity, OperationSide.BUY)

    @Transactional
    fun sell(userId: UUID, ticker: String, quantity: BigDecimal): TradeResult =
        execute(userId, ticker, quantity, OperationSide.SELL)

    @Transactional(readOnly = true)
    fun history(userId: UUID, limit: Int): List<TradeResult> {
        val rows = transactions.findAllByUserIdOrderByCreatedAtDesc(userId, PageRequest.of(0, limit.coerceIn(1, 200)))
        val byInstrumentId = instruments.findAllById(rows.map { it.instrumentId }.distinct()).associateBy { it.id }
        return rows.map {
            val inst = byInstrumentId[it.instrumentId] ?: error("Instrument not found")
            TradeResult(it.id, it.side, inst.ticker, it.price, it.quantity, it.total(), it.createdAt)
        }
    }

    private fun execute(userId: UUID, ticker: String, quantity: BigDecimal, side: OperationSide): TradeResult {
        require(quantity > BigDecimal.ZERO) { "Quantity must be positive" }

        val instrument = instruments.findByTicker(ticker).orElseThrow { error("Instrument not found") }
        val price = marketRedis.getLatestPrice(ticker)?.let(::BigDecimal) ?: error("No latest price for $ticker")
        val total = price.multiply(quantity)

        val balance = balances.findById(userId).orElseThrow { error("Balance not found") }
        if (balance.currency != instrument.currency) error("Currency mismatch")

        val portfolio = portfolios.findByUserId(userId).orElseGet { portfolios.save(PortfolioEntity(UUID.randomUUID(), userId)) }

        val positionId = PortfolioPositionId(portfolioId = portfolio.id, instrumentId = instrument.id)
        val position = positions.findById(positionId).orElse(null)

        when (side) {
            OperationSide.BUY -> {
                if (balance.amount < total) error("Insufficient funds")
                balance.amount = balance.amount.subtract(total)
                val newQty = (position?.quantity ?: BigDecimal.ZERO).add(quantity)
                positions.save(PortfolioPositionEntity(positionId, newQty))
            }

            OperationSide.SELL -> {
                val currentQty = position?.quantity ?: BigDecimal.ZERO
                if (currentQty < quantity) error("Insufficient asset quantity")
                val newQty = currentQty.subtract(quantity)
                if (newQty == BigDecimal.ZERO) {
                    positions.deleteById(positionId)
                } else {
                    positions.save(PortfolioPositionEntity(positionId, newQty))
                }
                balance.amount = balance.amount.add(total)
            }
        }

        balances.save(balance)

        val tx = transactions.save(
            TransactionEntity(
                id = UUID.randomUUID(),
                userId = userId,
                instrumentId = instrument.id,
                side = side,
                price = price,
                quantity = quantity
            )
        )
        return TradeResult(tx.id, tx.side, ticker, tx.price, tx.quantity, tx.total(), tx.createdAt)
    }
}

