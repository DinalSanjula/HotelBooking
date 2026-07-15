package com.hilton.hotel.service;


import com.hilton.hotel.domain.Room;
import com.hilton.hotel.dto.request.RoomRequest;
import com.hilton.hotel.dto.response.RoomResponse;
import com.hilton.hotel.exception.DuplicateResourceException;
import com.hilton.hotel.exception.ResourceNotFoundException;
import com.hilton.hotel.repository.RoomRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomService {

    private final RoomRepository roomRepository;

    @Transactional(readOnly  = true)
    public List<Room> getAllrooms(){
        return roomRepository.findAll();
    };

    @Transactional(readOnly = true)
    public Room getRoomById(Long id){
        return roomRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(id.toString() ));
    }

    @Transactional
    public RoomResponse createRoom(RoomRequest roomRequest){

        if(roomRepository.existsByRoomNumber(roomRequest.getRoomNumber())){
            throw new DuplicateResourceException("Room number: "+ roomRequest.getRoomNumber()+ " already exists");
        }

        Room room = Room.builder()
                .roomNumber(roomRequest.getRoomNumber())
                .type(roomRequest.getType())
                .pricePerNight(roomRequest.getPricePerNight())
                .status(roomRequest.getStatus())
                .capacity(roomRequest.getCapacity())
                .description(roomRequest.getDescription())
                .build();

        return toResponse(roomRepository.save(room));
    }

    private RoomResponse toResponse(Room room) {

        return RoomResponse.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .type(room.getType().name())
                .pricePerNight(room.getPricePerNight())
                .status(room.getStatus().name())
                .capacity(room.getCapacity())
                .description(room.getDescription())
                .build();
    }

    public RoomResponse updateRoom(Long id, RoomRequest roomRequest) {
        Room room = getRoomById(id);

        if (roomRepository.existsByRoomNumber(roomRequest.getRoomNumber()) && !room.getRoomNumber().equals(roomRequest.getRoomNumber())) {
            throw new DuplicateResourceException("Room number: " + roomRequest.getRoomNumber() + " already exists");
        }

        room.setRoomNumber(roomRequest.getRoomNumber());
        room.setType(roomRequest.getType());
        room.setPricePerNight(roomRequest.getPricePerNight());
        room.setStatus(roomRequest.getStatus());
        room.setCapacity(roomRequest.getCapacity());
        room.setDescription(roomRequest.getDescription());

        return toResponse(roomRepository.save(room));
    }



}

