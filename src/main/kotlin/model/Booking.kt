package org.example.model

import org.example.model.enums.BookingStatus
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.math.BigDecimal
import java.time.Instant

@Document(collection = "bookings")
data class Booking(
    @Id
    val id: String? = null,
    val userId: String,
    val amount: BigDecimal,
    val currency: String,
    val country: String,
    val token: String,
    val status: BookingStatus = BookingStatus.NEW,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now(),
    val paymentId: String? = null
)
