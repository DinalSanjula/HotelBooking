package com.hilton.hotel.repository;

import com.hilton.hotel.domain.Room;
import com.hilton.hotel.domain.RoomStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    //get all available rooms
    List<Room> findByStatus(RoomStatus status);

    boolean existsByRoomNumber(String roomNumber);

}
