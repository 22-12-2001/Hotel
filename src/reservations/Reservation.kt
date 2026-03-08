package reservations

import java.time.temporal.ChronoUnit
import java.time.LocalDate

class Reservation(
    val room: Room,
    val guest: Guest,
    val startDate: LocalDate,
    val endDate: LocalDate
) {
    fun totalCost(): Double {
        val nights = ChronoUnit.DAYS.between(startDate, endDate)
        return nights * room.pricePerNight
    }
}
