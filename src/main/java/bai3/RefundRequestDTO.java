package bai3;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RefundRequestDTO {
    @NotBlank(message = "Transaction code cannot be blank")
    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "Invalid transaction code format"
    )
    private String transactionCode;

    @Positive(message = "Amount must be greater than 0")
    private Double amount;
}