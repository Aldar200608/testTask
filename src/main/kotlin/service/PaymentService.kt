package org.example.service

import org.example.dto.PaymentRequestDto
import org.example.dto.PaymentResponse
import org.example.dto.ProviderPaymentRequest
import org.example.model.Payment
import org.example.model.enums.BookingStatus
import org.example.model.enums.PaymentStatus
import org.example.provider.InternationalPaymentProvider
import org.example.provider.RussianPaymentProvider
import org.example.repository.BookingRepository
import org.example.repository.PaymentRepository
import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.time.Instant

@Service
class PaymentService(
    private val bookingRepository: BookingRepository,
    private val paymentRepository: PaymentRepository,
    private val russianProvider: RussianPaymentProvider,
    private val internationalProvider: InternationalPaymentProvider,
    private val bookingService: BookingService
) {

    fun pay(request: PaymentRequestDto, userId: String): PaymentResponse {
        val booking = bookingRepository.findByToken(request.token)
            ?: throw IllegalArgumentException("Booking not found by token")

        if (booking.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }

        if (booking.status != BookingStatus.NEW) {
            throw IllegalStateException("Booking already processed")
        }

        val provider = if (booking.country.uppercase() == "RU") russianProvider else internationalProvider

        val providerCode = if (booking.country.uppercase() == "RU") "RUS" else "INTL"


        val providerResult = provider.pay(
            ProviderPaymentRequest(
                amountMinor = booking.amount.multiply(BigDecimal(100)).toLong(),
                currency = booking.currency,
                cardNumber = request.cardNumber
            )
        )

        val payment = Payment(
            bookingId = booking.id!!,
            userId = userId,
            provider = providerCode,
            externalId = providerResult.externalId,
            status = providerResult.status
        )

        val saved = paymentRepository.save(payment)

        if (saved.status == PaymentStatus.SUCCESS) {
            val updatedBooking = booking.copy(
                status = BookingStatus.PAID,
                paymentId = saved.id,
                updatedAt = Instant.now()
            )
            bookingRepository.save(updatedBooking)
        } else {
            // только привяжем paymentId
            bookingService.updateBookingPayment(booking.id!!, saved.id!!)
        }

        return saved.toResponse()
    }

    fun getPayment(id: String, userId: String): PaymentResponse {
        val payment = paymentRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Payment not found") }

        if (payment.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }

        return payment.toResponse()
    }

    fun getStatus(id: String, userId: String): PaymentStatus {
        val payment = paymentRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Payment not found") }

        if (payment.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }
        return payment.status
    }

    fun updatePendingPayments() {
        val pendingPayments = paymentRepository.findAllByStatus(PaymentStatus.PENDING)

        pendingPayments.forEach { payment ->
            val provider = if (payment.provider == "RUS") russianProvider else internationalProvider
            val newStatus = provider.checkStatus(payment.externalId)

            if (newStatus != payment.status) {
                val updated = payment.copy(
                    status = newStatus,
                    updatedAt = Instant.now()
                )
                val saved = paymentRepository.save(updated)

                if (newStatus == PaymentStatus.SUCCESS) {
                    val booking = bookingRepository.findById(payment.bookingId)
                        .orElseThrow { IllegalArgumentException("Booking not found") }

                    val updatedBooking = booking.copy(
                        status = BookingStatus.PAID,
                        paymentId = saved.id,
                        updatedAt = Instant.now()
                    )
                    bookingRepository.save(updatedBooking)
                }
            }
        }
    }

    private fun Payment.toResponse() = PaymentResponse(
        id = this.id!!,
        bookingId = this.bookingId,
        status = this.status,
        provider = this.provider,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
