package org.example.dto

import org.example.model.enums.PaymentStatus

data class ProviderPaymentResult(
    val externalId: String,
    val status: PaymentStatus
)
