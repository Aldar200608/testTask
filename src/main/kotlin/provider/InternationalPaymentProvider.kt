package org.example.provider

import org.example.dto.ProviderPaymentRequest
import org.example.dto.ProviderPaymentResult
import org.example.model.enums.PaymentStatus
import org.springframework.stereotype.Component
import java.util.UUID
import kotlin.random.Random
import java.util.concurrent.ConcurrentHashMap

@Component
class InternationalPaymentProvider : PaymentProvider {

    private val storage = ConcurrentHashMap<String, PaymentStatus>()

    override fun pay(request: ProviderPaymentRequest): ProviderPaymentResult {
        val externalId = "INTL-" + UUID.randomUUID()
        storage[externalId] = PaymentStatus.PENDING
        return ProviderPaymentResult(
            externalId = externalId,
            status = PaymentStatus.PENDING
        )
    }

    override fun checkStatus(externalId: String): PaymentStatus {
        val current = storage[externalId] ?: PaymentStatus.PENDING

        if (current == PaymentStatus.PENDING) {
            val newStatus = if (Random.nextBoolean()) PaymentStatus.SUCCESS else PaymentStatus.FAILED
            storage[externalId] = newStatus
            return newStatus
        }

        return current
    }
}