package app.rmpapiservice.data.jpa

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.util.UUID

@Entity
@Table(name = "balances")
class BalanceEntity(
    @Id
    @Column(name = "user_id", nullable = false)
    var userId: UUID,

    @Column(name = "currency", nullable = false)
    var currency: String,

    @Column(name = "amount", nullable = false, precision = 20, scale = 8)
    var amount: BigDecimal
)

