package pl.wsb.hotelbook.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.hotelbook.service.entity.HotelService;

import java.util.List;

public interface HotelServiceRepository extends JpaRepository<HotelService, Long> {

    List<HotelService> findByAvailableTrue();
}
