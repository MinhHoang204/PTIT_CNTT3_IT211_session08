package bai2;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SanitizationAspect {
    @Around("""
            execution(* com.example.airline.service.TicketService.bookTicket(..))
            """)
    public Object sanitizePassengerName(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String flightNumber = (String) args[0];
        String passengerName = (String) args[1];

        passengerName = passengerName
                .trim()
                .replaceAll("\\s+", " ")
                .toUpperCase();

        args[1] = passengerName;

        return joinPoint.proceed(args);
    }
}