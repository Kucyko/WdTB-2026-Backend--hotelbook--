package pl.wsb.hotelbook.reservation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.hotelbook.reservation.entity.ReservationService;

import java.util.List;

public interface ReservationServiceRepository extends JpaRepository<ReservationService, Long> {

    // P3: popularność usług, od największej ilości
    @Query("""
            select s.name as serviceName, count(rs) as orders, sum(rs.quantity) as totalQuantity
            from ReservationService rs join rs.service s
            group by s.name
            order by sum(rs.quantity) desc
            """)
    List<ServicePopularity> servicePopularity();
}