package com.example.ptit_cntt4_it213_session06_exercise01.config;

import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferRequest;
import com.example.ptit_cntt4_it213_session06_exercise01.dto.TransferResponse;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class BankTransferToolCallbackConfig {

    @Bean
    public ToolCallback bankTransferToolCallback(
            Function<TransferRequest, TransferResponse> bankTransferTool
    ) {

        return FunctionToolCallback
                .builder("bankTransferTool", bankTransferTool)
                .description("""
                        Thực hiện chuyển khoản ngân hàng giả lập.

                        Sử dụng tool này khi người dùng yêu cầu thực hiện
                        một giao dịch chuyển tiền từ tài khoản nguồn sang
                        tài khoản nhận.

                        Parameters:
                        - senderAccountId: ID tài khoản nguồn.
                        - receiverAccountNumber: Số tài khoản người nhận.
                        - bankCode: Mã ngân hàng nhận tiền. Các mã hợp lệ:
                          VCB, TCB, MB, BIDV, CTG.
                        - amount: Số tiền cần chuyển bằng VND.
                        - description: Nội dung chuyển khoản.

                        Tool sử dụng số dư tài khoản nguồn giả lập
                        là 10,000,000 VND.

                        Nếu số dư đủ, giao dịch trả về SUCCESS và
                        transactionId ngẫu nhiên.

                        Nếu số dư không đủ, giao dịch trả về FAILED
                        và thông báo tương ứng.
                        """)
                .inputType(TransferRequest.class)
                .build();
    }
}