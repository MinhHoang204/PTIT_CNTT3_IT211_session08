package bai3;

import com.example.payment.dto.*;
import com.example.payment.entity.Transaction;
import com.example.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public Transaction domestic(
            @Valid @RequestBody
            PaymentRequestDTO request
    ) {

        return paymentService.processDomesticPayment(
                request.getAmount(),
                request.getCurrency()
        );
    }

    @PostMapping("/international")
    public Transaction international(
            @RequestHeader("X-OTP") String otp,
            @Valid @RequestBody
            PaymentRequestDTO request
    ) {

        return paymentService.processInternationalPayment(
                request.getAmount(),
                request.getCurrency()
        );
    }

    @PostMapping("/refund")
    public Transaction refund(
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody
            RefundRequestDTO request
    ) {

        return paymentService.processRefund(
                request.getTransactionCode(),
                request.getAmount()
        );
    }
}