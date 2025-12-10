package org.example.dto

import org.example.model.enums.PaymentStatus
import java.time.Instant

data class PaymentResponse(
    val id: String,
    val bookingId: String,
    val status: PaymentStatus,
    val provider: String,
    val createdAt: Instant,
    val updatedAt: Instant
)
