package bai2;

import com.example.airline.entity.ErrorLog;
import com.example.airline.repository.ErrorLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class FailureLoggingAspect {
    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut = """
                       execution(* com.example.airline.service..*(..))
                       """,
            throwing = "ex"
    )
    public void logFailure(
            JoinPoint joinPoint,
            Exception ex
    ) {

        ErrorLog log = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName(
                        joinPoint.getSignature().getName()
                )
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(log);
    }
}