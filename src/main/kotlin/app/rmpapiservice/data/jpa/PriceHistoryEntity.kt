package app.rmpapiservice.data.jpa

import jakarta.persistence.Column
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "price_history")
class PriceHistoryEntity(
    @EmbeddedId
    var id: PriceHistoryId,

    @Column(name = "price", nullable = false, precision = 20, scale = 8)
    var price: BigDecimal
)

@jakarta.persistence.Embeddable
class PriceHistoryId(
    @Column(name = "instrument_id", nullable = false)
    var instrumentId: UUID,

    @Column(name = "ts", nullable = false)
    var ts: Instant
) : java.io.Serializable

