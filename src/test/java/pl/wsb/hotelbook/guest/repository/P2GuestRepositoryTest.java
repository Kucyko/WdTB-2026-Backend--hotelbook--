package pl.wsb.hotelbook.guest.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.hotelbook.guest.entity.Guest;
import pl.wsb.hotelbook.reservation.entity.ReservationStatus;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2GuestRepositoryTest {

    @Autowired
    private GuestRepository guests;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy goście mają co najmniej jedną rezerwację o podanym statusie? Każdy gość tylko raz")
    void p2GuestsWithConfirmedReservation() {
        List<Guest> found = guests.guestsWithStatus(ReservationStatus.CONFIRMED);

        // Anna ma 2 rezerwacje CONFIRMED (data.sql + p2.sql, na liście jest raz
        assertThat(found).extracting(Guest::getFullName).containsExactly("Anna Kowalska");
    }

    @Test
    @DisplayName("P2 Status CANCELLED: tylko Maria Lewandowska")
    void p2GuestsWithCancelledReservation() {
        List<Guest> found = guests.guestsWithStatus(ReservationStatus.CANCELLED);

        assertThat(found).extracting(Guest::getFullName).containsExactly("Maria Lewandowskaa");
    }
}
