package com.hilton.hotel.controller;


import com.hilton.hotel.dto.request.RoomRequest;
import com.hilton.hotel.dto.response.RoomResponse;
import com.hilton.hotel.exception.ResourceNotFoundException;
import com.hilton.hotel.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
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
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<RoomResponse> createRoom(@Valid @RequestBody RoomRequest roomRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.createRoom(roomRequest));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<RoomResponse> updateRoom(@PathVariable Long id, @Valid @RequestBody RoomRequest roomRequest) {

        return ResponseEntity.ok(roomService.updateRoom(id, roomRequest));
    }


}
