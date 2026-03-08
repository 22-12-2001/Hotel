package ReservationsPruebas
import reservations.*

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate

class HotelTest {

    private lateinit var hotel: Hotel
    private lateinit var room: Room
    private lateinit var guest: Guest

    @BeforeEach
    fun setup() {
        hotel = Hotel()
        room = Room(101, "Suite", 100.0)
        guest = Guest("Juan Pérez", "12345678")

        hotel.addRoom(room)
    }

    @Test
    fun `should create reservation when room is available`() {
        val entry = LocalDate.of(2026, 1, 1)
        val exit = LocalDate.of(2026, 1, 3)

        val reservation = hotel.reserveRoom(guest, room.number, entry, exit)

        assertNotNull(reservation)
        assertEquals(1, hotel.getReservations().size)
    }

    @Test
    fun `should not allow reservation when dates overlap`() {
        val entry = LocalDate.of(2026, 1, 1)
        val exit = LocalDate.of(2026, 1, 5)

        hotel.reserveRoom(guest, room.number, entry, exit)

        val exception = assertThrows(IllegalStateException::class.java) {
            hotel.reserveRoom(guest, room.number, entry, exit)
        }

        assertEquals("Room not available", exception.message)
    }

    @Test
    fun `should calculate total cost correctly`() {
        val entry = LocalDate.of(2026, 1, 1)
        val exit = LocalDate.of(2026, 1, 4)

        val reservation = hotel.reserveRoom(guest, room.number, entry, exit)

        assertEquals(300.0, reservation.totalCost())
    }

    @Test
    fun `should cancel reservation and free room`() {
        val entry = LocalDate.of(2026, 1, 1)
        val exit = LocalDate.of(2026, 1, 3)

        val reservation = hotel.reserveRoom(guest, room.number, entry, exit)

        hotel.cancelReservation(reservation)

        assertEquals(0, hotel.getReservations().size)
    }

}

