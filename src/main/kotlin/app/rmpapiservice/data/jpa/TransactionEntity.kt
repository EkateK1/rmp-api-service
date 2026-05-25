package app.rmpapiservice.data.jpa

import app.rmpapiservice.domain.OperationSide
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "transactions")
class TransactionEntity(
    @Id
    @Column(name = "id", nullable = false)
    var id: UUID,

    @Column(name = "user_id", nullable = false)
    var userId: UUID,

    @Column(name = "instrument_id", nullable = false)
    var instrumentId: UUID,

    @Enumerated(EnumType.STRING)
    @Column(name = "side", nullable = false)
    var side: OperationSide,

    @Column(name = "price", nullable = false, precision = 20, scale = 8)
    var price: BigDecimal,

    @Column(name = "quantity", nullable = false, precision = 20, scale = 8)
    var quantity: BigDecimal,

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant = Instant.now()
) {
    fun total(): BigDecimal = price.multiply(quantity)
}

