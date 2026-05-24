package bai3;

import com.example.payment.annotation.RequireOtp;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class OtpSecurityAspect {
    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void validateOtp(
            RequireOtp requireOtp
    ) {

        String otp = request.getHeader("X-OTP");

        if (!"123456".equals(otp)) {
            throw new SecurityException(
                    "Invalid OTP"
            );
        }
    }
}