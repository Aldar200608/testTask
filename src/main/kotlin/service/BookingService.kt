package org.example.service

import org.example.model.enums.BookingStatus
import org.example.dto.BookingResponse
import org.example.dto.CreateBookingRequest
import org.example.model.Booking
import org.example.repository.BookingRepository
import org.springframework.stereotype.Service
import java.time.Instant
import java.util.UUID

@Service
class BookingService(
    private val bookingRepository: BookingRepository) {

    fun createBooking(request: CreateBookingRequest, userId: String): BookingResponse {
        val booking = Booking(
            userId = userId,
            amount = request.amount,
            currency = request.currency,
            country = request.country,
            token = UUID.randomUUID().toString()
        )

        val saved = bookingRepository.save(booking)
        return saved.toResponse()
    }

    fun getBooking(id: String, userId: String): BookingResponse {
        val booking = bookingRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Booking not found") }

        if (booking.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }

        return booking.toResponse()
    }

    fun cancelBooking(id: String, userId: String): BookingResponse {
        val booking = bookingRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Booking not found") }

        if (booking.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }

        if (booking.status != BookingStatus.NEW) {
            throw IllegalStateException("Only NEW bookings can be cancelled")
        }

        val updated = booking.copy(
            status = BookingStatus.CANCELED,
            updatedAt = Instant.now()
        )

        return bookingRepository.save(updated).toResponse()
    }

    fun getStatus(id: String, userId: String): BookingStatus {
        val booking = bookingRepository.findById(id)
            .orElseThrow { IllegalArgumentException("Booking not found") }

        if (booking.userId != userId) {
            throw IllegalAccessException("Forbidden")
        }

        return booking.status
    }

    fun updateBookingPayment(bookingId: String, paymentId: String) {
        val booking = bookingRepository.findById(bookingId)
            .orElseThrow { IllegalArgumentException("Booking not found") }

        val updated = booking.copy(
            paymentId = paymentId,
            updatedAt = Instant.now()
        )

        bookingRepository.save(updated)
    }

    private fun Booking.toResponse() = BookingResponse(
        id = this.id!!,
        amount = this.amount,
        currency = this.currency,
        country = this.country,
        status = this.status,
        token = this.token,
        paymentId = this.paymentId,
        createdAt = this.createdAt,
        updatedAt = this.updatedAt
    )
}
