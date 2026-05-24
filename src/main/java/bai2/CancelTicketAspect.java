package bai2;

import com.example.airline.entity.Ticket;
import com.example.airline.repository.FlightRepository;
import com.example.airline.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class CancelTicketAspect {
    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before("""
            execution(* com.example.airline.service.TicketService.cancelTicket(..))
            && args(ticketId)
            """)
    public void validateCancelRule(
            Long ticketId
    ) {

        Ticket ticket = ticketRepository
                .findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found"));

        Boolean canCancel = flightRepository
                .canCancelTicket(ticket.getFlightId());

        if (Boolean.FALSE.equals(canCancel)) {
            throw new RuntimeException(
                    "Cannot cancel ticket within 24 hours before departure"
            );
        }
    }
}