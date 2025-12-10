package org.example.repository

import org.example.model.Payment
import org.example.model.enums.PaymentStatus
import org.springframework.data.mongodb.repository.MongoRepository

interface PaymentRepository : MongoRepository<Payment, String> {
    fun findAllByUserId(userId: String): List<Payment>
    fun findAllByStatus(status: PaymentStatus): List<Payment>
}
