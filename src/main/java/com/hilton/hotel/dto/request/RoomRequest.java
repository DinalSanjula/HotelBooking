package com.hilton.hotel.dto.request;


import com.hilton.hotel.domain.RoomStatus;
import com.hilton.hotel.domain.RoomType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class RoomRequest {

    @NotBlank(message = "Room number is required")
    @Size(max = 10,message = "Room number cannot exceed 10 characters")
    private String roomNumber;

    @NotBlank(message = "Room type is required")
    private RoomType type;

    @NotNull(message = "Price per night is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal pricePerNight;

    @NotBlank(message = "Room status is required")
    private RoomStatus status;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    @Max(value = 5, message = "Capacity cannot exceed 10")
    private Integer capacity;

    @Size(max = 1000,message = "Description cannot exceed 1000 characters")
    private String description;
}
