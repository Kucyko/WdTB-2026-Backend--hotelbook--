package pl.wsb.hotelbook.guest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.hotelbook.guest.entity.Guest;
import pl.wsb.hotelbook.reservation.entity.ReservationStatus;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {

    @Query("""
            select distinct g
            from Reservation r join r.guest g
            where r.status = :status
            order by g.fullName
            """)
    List<Guest> guestsWithStatus(@Param("status") ReservationStatus status);
}
