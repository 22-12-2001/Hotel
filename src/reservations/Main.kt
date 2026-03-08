package reservations

import java.time.LocalDate

fun main() {

    val hotel = Hotel()

    val room1 = Room(101, "Suite", 120.0)
    hotel.addRoom(room1)

    val guest = Guest("Juan Perez", "12345678")

    val start = LocalDate.of(2026, 3, 1)
    val end = LocalDate.of(2026, 3, 5)

    val reservation = hotel.reserveRoom(guest, 101, start, end)

    println("Reserva creada")
    println("Costo total: ${reservation.totalCost()}")

    hotel.cancelReservation(reservation)

    println("Reserva cancelada — habitación liberada")
}
