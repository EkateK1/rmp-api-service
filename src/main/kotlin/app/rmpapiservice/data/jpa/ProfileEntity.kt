package app.rmpapiservice.data.jpa

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "profiles")
class ProfileEntity(
    @Id
    @Column(name = "user_id", nullable = false)
    var userId: UUID,

    @Column(name = "first_name")
    var firstName: String? = null,

    @Column(name = "last_name")
    var lastName: String? = null
)

