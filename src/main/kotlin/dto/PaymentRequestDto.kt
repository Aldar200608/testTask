package org.example.dto

import jakarta.validation.constraints.NotBlank

data class PaymentRequestDto(
    @field:NotBlank
    val token: String,

    @field:NotBlank
    val cardNumber: String,
    @field:NotBlank
    val cardHolder: String,
    @field:NotBlank
    val expiryMonth: String,
    @field:NotBlank
    val expiryYear: String,
    @field:NotBlank
    val cvv: String
)
