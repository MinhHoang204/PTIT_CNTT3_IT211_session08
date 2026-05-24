package bai3;

import com.example.payment.annotation.RequireManagerApproval;
import com.example.payment.annotation.RequireOtp;
import com.example.payment.entity.Transaction;
import com.example.payment.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(
            Double amount,
            String currency
    ) {

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .type("DOMESTIC")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireOtp
    public Transaction processInternationalPayment(
            Double amount,
            String currency
    ) {

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .type("INTERNATIONAL")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireManagerApproval
    public Transaction processRefund(
            String transactionCode,
            Double amount
    ) {

        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(amount)
                .type("REFUND")
                .build();

        return transactionRepository.save(transaction);
    }
}