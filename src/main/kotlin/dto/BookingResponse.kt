package org.example.dto

import org.example.model.enums.BookingStatus
import java.math.BigDecimal
import java.time.Instant

data class BookingResponse(
    val id: String,
    val amount: BigDecimal,
    val currency: String,
    val country: String,
    val status: BookingStatus,
    val token: String,
    val paymentId: String?,
    val createdAt: Instant,
    val updatedAt: Instant
)
