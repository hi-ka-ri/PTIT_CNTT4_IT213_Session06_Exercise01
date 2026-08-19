package com.example.ptit_cntt4_it213_session06_exercise01.config;

import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferRequest;
import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;

@Configuration
public class BankTransferToolConfig {

    /**
     * Tool giả lập nghiệp vụ chuyển khoản ngân hàng.
     *
     * Số dư tài khoản nguồn được giả lập cố định:
     * 10,000,000 VND.
     *
     * Nếu số tiền chuyển <= số dư:
     * -> SUCCESS
     * -> sinh transactionId
     *
     * Nếu số tiền chuyển > số dư:
     * -> FAILED
     * -> thông báo không đủ số dư.
     */
    @Bean(name = "bankTransferTool")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {

        return request -> {

            // Số dư tài khoản nguồn giả lập
            BigDecimal currentBalance = new BigDecimal("10000000");

            // Kiểm tra số tiền
            if (request.amount().compareTo(currentBalance) > 0) {

                System.out.println(
                        "[BANK-TRANSFER-TOOL] Transfer FAILED - insufficient balance"
                );

                return new TransferResponse(
                        null,
                        "FAILED",
                        "Insufficient balance. Current balance: "
                                + currentBalance
                                + " VND"
                );
            }

            // Sinh mã giao dịch
            String transactionId =
                    "TXN-"
                            + UUID.randomUUID()
                            .toString()
                            .substring(0, 8)
                            .toUpperCase();

            System.out.println(
                    "[BANK-TRANSFER-TOOL] Transfer SUCCESS - transactionId="
                            + transactionId
            );

            return new TransferResponse(
                    transactionId,
                    "SUCCESS",
                    "Transfer successful from account "
                            + request.senderAccountId()
                            + " to account "
                            + request.receiverAccountNumber()
                            + " at bank "
                            + request.bankCode()
                            + " with amount "
                            + request.amount()
                            + " VND"
            );
        };
    }
}