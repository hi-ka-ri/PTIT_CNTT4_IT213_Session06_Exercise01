package com.example.ptit_cntt4_it213_session06_exercise01.dto;

public record TransferResponse(
        String transactionId,
        String status,
        String message
) {
}