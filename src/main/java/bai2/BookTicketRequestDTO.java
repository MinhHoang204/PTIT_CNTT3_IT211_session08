package bai2;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookTicketRequestDTO {
    @NotBlank(message = "Flight number cannot be blank")
    private String flightNumber;

    @NotBlank(message = "Passenger name cannot be blank")
    private String passengerName;
}