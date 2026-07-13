package com.hilton.hotel.controller;


import com.hilton.hotel.dto.response.RoomResponse;
import com.hilton.hotel.exception.ResourceNotFoundException;
import com.hilton.hotel.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public ResponseEntity<List<RoomResponse>>getAllRooms(){

        List<RoomResponse> rooms = roomService.getAllrooms().stream()
                .map(room -> RoomResponse.from(room)).toList();


        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoomResponse> getRoomById(@PathVariable Long id) throws ResourceNotFoundException {
        return ResponseEntity.ok(RoomResponse.from(roomService.getRoomById(id)));

    };


}
