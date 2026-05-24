package bai2;

import com.example.airline.entity.Flight;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Optional<Flight> findByFlightNumber(String flightNumber);
    @Query("""
           SELECT CASE
                    WHEN (
                        TIMESTAMPDIFF(HOUR, CURRENT_TIMESTAMP, f.departureTime)
                    ) >= 24
                    THEN true
                    ELSE false
                  END
           FROM Flight f
           WHERE f.id = :flightId
           """)
    Boolean canCancelTicket(
            @Param("flightId") Long flightId
    );
}