package com.hilton.hotel.service;


import com.hilton.hotel.domain.Room;
import com.hilton.hotel.dto.response.RoomResponse;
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

}

