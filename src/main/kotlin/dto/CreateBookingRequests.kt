package org.example.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import java.math.BigDecimal

data class CreateBookingRequest(
    @field:Min(1)
    val amount: BigDecimal,

    @field:NotBlank
    val currency: String,

    @field:NotBlank
    val country: String
)
