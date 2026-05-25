package app.rmpapiservice.data.jpa

import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface BalanceRepository : JpaRepository<BalanceEntity, UUID>

