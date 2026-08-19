package com.example.ptit_cntt4_it213_session06_exercise01.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record TransferRequest(

        @NotBlank(message = "Sender account ID is required")
        String senderAccountId,

        @NotBlank(message = "Receiver account number is required")
        String receiverAccountNumber,

        @NotBlank(message = "Bank code is required")
        @Pattern(
                regexp = "^(VCB|TCB|MB|BIDV|CTG)$",
                message = "Bank code must be valid (e.g., VCB, TCB, MB, BIDV, CTG)"
        )
        String bankCode,

        @NotNull(message = "Amount is required")
        @DecimalMin(
                value = "10000.00",
                message = "Amount must be at least 10,000 VND"
        )
        BigDecimal amount,

        @Size(
                max = 255,
                message = "Description must not exceed 255 characters"
        )
        String description
) {
}