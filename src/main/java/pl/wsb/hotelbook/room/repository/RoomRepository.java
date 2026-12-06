package pl.wsb.hotelbook.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.hotelbook.room.entity.Room;
import pl.wsb.hotelbook.room.entity.RoomType;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByAvailableTrueAndType(RoomType type);
}
