package org.example.provider

import org.example.dto.ProviderPaymentRequest
import org.example.dto.ProviderPaymentResult
import org.example.model.enums.PaymentStatus
import org.springframework.stereotype.Component
import java.util.*

@Component
class RussianPaymentProvider : PaymentProvider {

    override fun pay(request: ProviderPaymentRequest): ProviderPaymentResult {
        val externalId = "RUS-" + UUID.randomUUID()
        return ProviderPaymentResult(
            externalId = externalId,
            status = PaymentStatus.SUCCESS
        )
    }

    override fun checkStatus(externalId: String): PaymentStatus {
        return PaymentStatus.SUCCESS
    }
}