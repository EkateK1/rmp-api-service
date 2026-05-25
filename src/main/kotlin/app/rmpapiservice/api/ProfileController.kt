package app.rmpapiservice.api

import app.rmpapiservice.application.ProfileService
import app.rmpapiservice.infrastructure.security.currentUserId
import jakarta.validation.constraints.Size
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/profile")
@Validated
class ProfileController(private val profiles: ProfileService) {
    data class UpdateProfileRequest(
        @field:Size(max = 100) val firstName: String? = null,
        @field:Size(max = 100) val lastName: String? = null
    )

    @GetMapping
    fun me() = profiles.getProfile(currentUserId())

    @PatchMapping
    fun update(@RequestBody req: UpdateProfileRequest) {
        profiles.updateProfile(currentUserId(), req.firstName, req.lastName)
    }
}

