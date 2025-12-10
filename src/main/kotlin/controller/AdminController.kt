package org.example.controller

import org.example.model.Booking
import org.example.model.Payment
import org.example.repository.BookingRepository
import org.example.repository.PaymentRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/admin")
class AdminController(
    private val bookingRepository: BookingRepository,
    private val paymentRepository: PaymentRepository
) {

    @GetMapping("/bookings")
    fun getAllBookings(): List<Booking> = bookingRepository.findAll()

    @GetMapping("/payments")
    fun getAllPayments(): List<Payment> = paymentRepository.findAll()
}
