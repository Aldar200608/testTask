package org.example.dto

data class ProviderPaymentRequest(
    val amountMinor: Long,
    val currency: String,
    val cardNumber: String
)
