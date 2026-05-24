package bai3;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PaymentRequestDTO {
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotBlank(message = "Currency cannot be blank")
    private String currency;
}