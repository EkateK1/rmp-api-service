package app.rmpapiservice.data.jpa

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PortfolioPositionRepository : JpaRepository<PortfolioPositionEntity, PortfolioPositionId> {
    fun findAllByIdPortfolioId(portfolioId: UUID): List<PortfolioPositionEntity>
}

