package bai2;

import com.example.airline.dto.BookTicketRequestDTO;
import com.example.airline.entity.Ticket;
import com.example.airline.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/book")
    public Ticket bookTicket(
            @Valid @RequestBody
            BookTicketRequestDTO request
    ) {

        return ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName()
        );
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId
    ) {

        ticketService.cancelTicket(ticketId);

        return "Ticket canceled successfully";
    }
}