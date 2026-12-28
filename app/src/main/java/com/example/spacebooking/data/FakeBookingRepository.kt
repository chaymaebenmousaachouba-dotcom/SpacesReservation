package com.example.spacebooking.data

import com.example.spacebooking.model.Space
import com.example.spacebooking.model.Booking

object FakeBookingRepository {

    private val spaces = listOf(
        Space(1, "Pista Pàdel 1 (Cristall)", "Esport", 4, 16.0),
        Space(2, "Pista Pàdel 2 (Mur)", "Esport", 4, 12.0),
        Space(3, "Sala d'Estudi Silenciosa", "Estudi", 12, 0.0),
        Space(4, "Sala de Reunions i Projectes", "Estudi", 6, 5.0),
        Space(5, "Pista Poliesportiva Interior", "Esport", 10, 25.0)
    )

    private val hours = listOf(
        "09:00",
        "10:00",
        "11:00",
        "12:00",
        "16:00",
        "17:00",
        "18:00",
        "19:00"
    )

    private val bookings = mutableListOf(
        Booking(
            1, 1, "Pista Pàdel 1 (Cristall)",
            "10:00", "Laura Martínez", 4
        ),
        Booking(
            2, 3, "Sala d'Estudi Silenciosa",
            "16:00", "Marc Vila", 2
        )
    )

    private var nextId = 3

    fun getSpaces(): List<Space> {
        return spaces.toList()
    }

    fun searchSpaces(query: String): List<Space> {
        return spaces.filter {
            it.name.contains(query, ignoreCase = true)
        }
    }

    fun getHours(): List<String> {
        return hours.toList()
    }

    fun getBookings(): List<Booking> {
        return bookings.toList()
    }

    fun addBooking(
        space: Space,
        hour: String,
        userName: String,
        attendees: Int
    ) {
        val booking = Booking(
            nextId,
            space.id,
            space.name,
            hour,
            userName,
            attendees
        )

        bookings.add(booking)
        nextId++
    }

    fun removeBooking(id: Int) {
        bookings.removeAll { it.id == id }
    }
}