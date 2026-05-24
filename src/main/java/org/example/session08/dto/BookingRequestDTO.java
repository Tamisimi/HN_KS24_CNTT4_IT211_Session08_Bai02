package org.example.session08.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookingRequestDTO {

    @NotBlank(message = "Flight number không được để trống")
    private String flightNumber;

    @NotBlank(message = "Passenger name không được để trống")
    private String passengerName;
}