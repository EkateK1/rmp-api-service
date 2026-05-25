package app.rmpapiservice.data.jpa

import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface PortfolioRepository : JpaRepository<PortfolioEntity, UUID> {
    fun findByUserId(userId: UUID): Optional<PortfolioEntity>
}

