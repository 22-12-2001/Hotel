package reservations

class Guest(
    val name: String,
    val dni: String
) {
    private val history = mutableListOf<Reservation>()

    fun addReservation(reservation: Reservation) {
        history.add(reservation)
    }

    fun removeReservation(reservation: Reservation) {
        history.remove(reservation)
    }

    fun getHistory(): List<Reservation> = history
}
