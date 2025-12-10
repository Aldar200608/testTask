package org.example.scheduler

import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Component
import org.example.service.PaymentService

@Component
class PaymentStatusScheduler(
    private val paymentService: PaymentService
) {

    @Scheduled(fixedDelay = 300000) // каждые 5 минут
    fun checkPendingPayments() {
        paymentService.updatePendingPayments()
    }
}
