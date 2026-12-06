package pl.wsb.hotelbook.reservation.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3ReservationServiceRepositoryTest {

    @Autowired
    private ReservationServiceRepository reservationServices;

    @Test
    @DisplayName("P3 Które usługi hotelowe cieszą się największym zainteresowaniem? Nazwa, liczba zamówień, łączna ilość")
    void p3ServicePopularity() {
        List<ServicePopularity> rows = reservationServices.servicePopularity();

        // data.sql: Śniadanie 2 zamówienia (2 + 2 = 4 szt.), Parking 1 zamówienie (1 szt.), Spa nikt nie zamówił
        assertThat(rows).hasSize(2);

        assertThat(rows.get(0).getServiceName()).isEqualTo("Śniadanie");
        assertThat(rows.get(0).getOrders()).isEqualTo(2);
        assertThat(rows.get(0).getTotalQuantity()).isEqualTo(4L);

        assertThat(rows.get(1).getServiceName()).isEqualTo("Parking");
        assertThat(rows.get(1).getOrders()).isEqualTo(1);
        assertThat(rows.get(1).getTotalQuantity()).isEqualTo(1L);
    }
}