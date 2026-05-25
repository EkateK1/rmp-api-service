package app.rmpapiservice.data.jpa

import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface InstrumentRepository : JpaRepository<InstrumentEntity, UUID> {
    fun findByTicker(ticker: String): Optional<InstrumentEntity>
}

