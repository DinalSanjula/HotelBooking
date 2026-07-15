package com.hilton.hotel.dto.response;


import com.hilton.hotel.domain.Room;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Builder
public class RoomResponse {

    private Long id;
    private String roomNumber;
    private String type;
    private BigDecimal pricePerNight;
    private String status;
    private Integer capacity;
    private String description;
    private LocalDateTime createdAt;

    public static RoomResponse from(Room room) {
        return RoomResponse.builder()
                .id(room.getId())
                .roomNumber(room.getRoomNumber())
                .type(room.getType().name())
                .pricePerNight(room.getPricePerNight())
                .status(room.getStatus().name())
                .capacity(room.getCapacity())
                .description(room.getDescription())
                .createdAt(room.getCreatedAt())
                .build();
    }

}
