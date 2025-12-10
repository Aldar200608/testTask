package org.example.repository

import org.example.model.Booking
import org.springframework.data.mongodb.repository.MongoRepository

interface BookingRepository : MongoRepository<Booking, String> {
    fun findAllByUserId(userId: String): List<Booking>
    fun findByToken(token: String): Booking?
}
