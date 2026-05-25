package app.rmpapiservice.data.jpa

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "instruments")
class InstrumentEntity(
    @Id
    @Column(name = "id", nullable = false)
    var id: UUID,

    @Column(name = "ticker", nullable = false, unique = true)
    var ticker: String,

    @Column(name = "name", nullable = false)
    var name: String,

    @Column(name = "currency", nullable = false)
    var currency: String,

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant = Instant.now()
)

