package app.rmpapiservice.data.jpa

import jakarta.persistence.Column
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.math.BigDecimal
import java.util.UUID

@Entity
@Table(name = "portfolio_positions")
class PortfolioPositionEntity(
    @EmbeddedId
    var id: PortfolioPositionId,

    @Column(name = "quantity", nullable = false, precision = 20, scale = 8)
    var quantity: BigDecimal
)

@jakarta.persistence.Embeddable
class PortfolioPositionId(
    @Column(name = "portfolio_id", nullable = false)
    var portfolioId: UUID,

    @Column(name = "instrument_id", nullable = false)
    var instrumentId: UUID
) : java.io.Serializable

