package bai3;

import com.example.payment.annotation.RequireManagerApproval;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ManagerApprovalAspect {
    private final HttpServletRequest request;

    @Before("@annotation(requireManagerApproval)")
    public void validateManagerRole(
            RequireManagerApproval requireManagerApproval
    ) {

        String role = request.getHeader("X-Role");

        if (!"MANAGER".equalsIgnoreCase(role)) {
            throw new SecurityException(
                    "Manager approval required"
            );
        }
    }
}