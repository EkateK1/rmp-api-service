package app.rmpapiservice.data.jpa

import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PriceHistoryRepository : JpaRepository<PriceHistoryEntity, PriceHistoryId> {
    fun findAllByIdInstrumentIdAndIdTsBetweenOrderByIdTsAsc(
        instrumentId: UUID,
        from: java.time.Instant,
        to: java.time.Instant,
        pageable: Pageable
    ): List<PriceHistoryEntity>
}

