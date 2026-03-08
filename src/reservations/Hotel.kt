package reservations
import java.time.LocalDate

class Hotel {

    private val rooms = mutableListOf<Room>()
    private val reservations = mutableListOf<Reservation>()

    fun addRoom(room: Room) {
        rooms.add(room)
    }

    fun reserveRoom(
        guest: Guest,
        roomNumber: Int,
        start: LocalDate,
        end: LocalDate
    ): Reservation {

        val room = rooms.find { it.number == roomNumber }
            ?: throw IllegalArgumentException("Room not found")

        if (!room.isAvailable(start, end))
            throw IllegalStateException("Room not available")

        val reservation = Reservation(room, guest, start, end)

        room.addReservation(reservation)
        guest.addReservation(reservation)
        reservations.add(reservation)

        return reservation
    }

    fun cancelReservation(reservation: Reservation) {
        reservation.room.removeReservation(reservation)
        reservation.guest.removeReservation(reservation)
        reservations.remove(reservation)
    }

    fun getReservations(): List<Reservation> = reservations
}
