package org.example.controller

import org.example.model.enums.PaymentStatus
import org.example.dto.PaymentRequestDto
import org.example.dto.PaymentResponse
import jakarta.validation.Valid
import org.example.service.PaymentService
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/payments")
class PaymentController(
    private val paymentService: PaymentService
) {

    @PostMapping
    fun pay(
        @RequestBody @Valid request: PaymentRequestDto,
        @AuthenticationPrincipal principal: UserDetails
    ): PaymentResponse {
        return paymentService.pay(request, principal.username)
    }

    @GetMapping("/{id}")
    fun getPayment(
        @PathVariable id: String,
        @AuthenticationPrincipal principal: UserDetails
    ): PaymentResponse {
        return paymentService.getPayment(id, principal.username)
    }

    @GetMapping("/{id}/status")
    fun getPaymentStatus(
        @PathVariable id: String,
        @AuthenticationPrincipal principal: UserDetails
    ): PaymentStatus {
        return paymentService.getStatus(id, principal.username)
    }
}
