package reservations

import java.time.LocalDate

class Room(
    val number: Int,
    val type: String,
    val pricePerNight: Double
) {
    private val reservations = mutableListOf<Reservation>()

    fun isAvailable(start: LocalDate, end: LocalDate): Boolean {
        return reservations.none {
            start < it.endDate && end > it.startDate
        }
    }

    fun addReservation(reservation: Reservation) {
        reservations.add(reservation)
    }

    fun removeReservation(reservation: Reservation) {
        reservations.remove(reservation)
    }

    fun getReservations(): List<Reservation> = reservations
}
