package org.example.provider

import org.example.dto.ProviderPaymentRequest
import org.example.dto.ProviderPaymentResult
import org.example.model.enums.PaymentStatus

interface PaymentProvider {
    fun pay(request: ProviderPaymentRequest): ProviderPaymentResult
    fun checkStatus(externalId: String): PaymentStatus
}
