package com.example.ptit_cntt4_it213_session06_exercise01.controller;

import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferRequest;
import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferResponse;
import jakarta.validation.Valid;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.web.bind.annotation.*;

import java.util.function.Function;

@RestController
@RequestMapping("/api/bank")
public class BankTransferController {

    private final Function<TransferRequest, TransferResponse> bankTransferTool;
    private final ToolCallback bankTransferToolCallback;

    public BankTransferController(
            Function<TransferRequest, TransferResponse> bankTransferTool,
            ToolCallback bankTransferToolCallback
    ) {
        this.bankTransferTool = bankTransferTool;
        this.bankTransferToolCallback = bankTransferToolCallback;
    }

    @PostMapping("/transfer")
    public TransferResponse transfer(
            @Valid @RequestBody TransferRequest request
    ) {

        return bankTransferTool.apply(request);
    }

    @GetMapping("/tool-info")
    public String toolInfo() {

        return """
                Tool name: bankTransferTool
                Description: Simulates a bank transfer.
                Input:
                - senderAccountId
                - receiverAccountNumber
                - bankCode
                - amount
                - description
                """;
    }
}