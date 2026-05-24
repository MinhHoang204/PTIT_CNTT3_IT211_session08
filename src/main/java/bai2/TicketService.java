package bai2;

import com.example.airline.entity.Flight;
import com.example.airline.entity.Ticket;
import com.example.airline.repository.FlightRepository;
import com.example.airline.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public Ticket bookTicket(
            String flightNumber,
            String passengerName
    ) {

        Flight flight = flightRepository
                .findByFlightNumber(flightNumber)
                .orElseThrow(() ->
                        new RuntimeException("Flight not found"));

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        flight.setAvailableSeats(
                flight.getAvailableSeats() - 1
        );

        Ticket ticket = Ticket.builder()
                .flightId(flight.getId())
                .passengerName(passengerName)
                .status("BOOKED")
                .build();

        return ticketRepository.save(ticket);
    }

    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository
                .findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException("Ticket not found"));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);
    }
}