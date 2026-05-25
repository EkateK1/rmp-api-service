package app.rmpapiservice.api

import app.rmpapiservice.application.AuthService
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.http.HttpStatus
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
@Validated
class AuthController(private val auth: AuthService) {
    data class RegisterRequest(
        @field:Email val email: String,
        @field:Size(min = 8, max = 200) val password: String,
        val firstName: String? = null,
        val lastName: String? = null
    )

    data class LoginRequest(
        @field:Email val email: String,
        @field:NotBlank val password: String
    )

    data class AuthResponse(val token: String)

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun register(@RequestBody req: RegisterRequest): AuthResponse =
        AuthResponse(auth.register(req.email, req.password, req.firstName, req.lastName).token)

    @PostMapping("/login")
    fun login(@RequestBody req: LoginRequest): AuthResponse =
        AuthResponse(auth.login(req.email, req.password).token)
}

