package reservations


import java.time.LocalDate

class HotelSystem {

    private val hotel = Hotel()

    fun runDemo() {

        val room1 = Room(101, "Single", 80.0)
        val room2 = Room(102, "Double", 120.0)

        hotel.addRoom(room1)
        hotel.addRoom(room2)

        val guest1 = Guest("Juan Perez", "123456")
        val guest2 = Guest("Maria Lopez", "654321")

        val start = LocalDate.of(2025, 6, 1)
        val end = LocalDate.of(2025, 6, 5)


        val reservation1 = hotel.reserveRoom(guest1, 101, start, end)

        println("Reservation created for ${guest1.name}")
        println("Room: ${reservation1.room.number}")
        println("Total cost: ${reservation1.totalCost()}")


        println("\nAll reservations:")
        hotel.getReservations().forEach {
            println("${it.guest.name} -> Room ${it.room.number}")
        }
    }
}