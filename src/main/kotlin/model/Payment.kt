package org.example.model

import org.example.model.enums.PaymentStatus

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant

@Document(collection = "payments")
data class Payment(
    @Id
    val id: String? = null,
    val bookingId: String,
    val userId: String,
    val provider: String,
    val externalId: String,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now()
)

