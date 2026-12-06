package pl.wsb.hotelbook.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.hotelbook.reservation.entity.Reservation;
import pl.wsb.hotelbook.room.entity.RoomType;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1ReservationRepositoryTest {

    @Autowired
    private ReservationRepository reservations;

    @Test
    @DisplayName("P1 Jakie rezerwacje dotyczą pokoi podanego typu? Od najwcześniejszej daty zameldowania")
    void p1ReservationsByRoomType() {
        List<Reservation> found = reservations.findByRoom_TypeOrderByCheckInAsc(RoomType.DOUBLE);

        // pokój 102 (DOUBLE): HB-2026-0002 (14.11) i HB-2026-0004 (23.12)
        assertThat(found)
                .extracting(Reservation::getReservationNumber)
                .containsExactly("HB-2026-0002", "HB-2026-0004");
    }

    @Test
    @DisplayName("P1 Typ pokoju SUITE: jedna rezerwacja")
    void p1SuiteReservations() {
        List<Reservation> found = reservations.findByRoom_TypeOrderByCheckInAsc(RoomType.SUITE);

        assertThat(found)
                .extracting(Reservation::getReservationNumber)
                .containsExactly("HB-2026-0003");
    }
}