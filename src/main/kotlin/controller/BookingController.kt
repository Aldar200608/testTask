package org.example.controller

import org.example.model.enums.BookingStatus
import org.example.dto.BookingResponse
import org.example.dto.CreateBookingRequest
import org.example.service.BookingService
import jakarta.validation.Valid
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/bookings")
class BookingController(
    private val bookingService: BookingService
) {

    @PostMapping
    fun createBooking(
        @RequestBody @Valid request: CreateBookingRequest,
        @AuthenticationPrincipal principal: UserDetails
    ): BookingResponse {
        return bookingService.createBooking(request, principal.username)
    }

    @GetMapping("/{id}")
    fun getBooking(
        @PathVariable id: String,
        @AuthenticationPrincipal principal: UserDetails
    ): BookingResponse {
        return bookingService.getBooking(id, principal.username)
    }

    @PostMapping("/{id}/cancel")
    fun cancelBooking(
        @PathVariable id: String,
        @AuthenticationPrincipal principal: UserDetails
    ): BookingResponse {
        return bookingService.cancelBooking(id, principal.username)
    }

    @GetMapping("/{id}/status")
    fun getBookingStatus(
        @PathVariable id: String,
        @AuthenticationPrincipal principal: UserDetails
    ): BookingStatus {
        return bookingService.getStatus(id, principal.username)
    }
}
