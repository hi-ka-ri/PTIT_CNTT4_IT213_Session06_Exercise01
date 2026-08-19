package com.example.ptit_cntt4_it213_session06_exercise01;

import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PtitCntt4It213Session06Exercise01Application {

    public static void main(String[] args) {

        SpringApplication.run(
                PtitCntt4It213Session06Exercise01Application.class,
                args
        );
    }

    @Bean
    CommandLineRunner toolStartupLogger(ToolCallback bankTransferToolCallback) {

        return args -> {

            System.out.println(
                    "=============================================="
            );

            System.out.println(
                    "Spring AI Tool registered successfully!"
            );

            System.out.println(
                    "Tool: bankTransferTool"
            );

            System.out.println(
                    "Tool type: FunctionToolCallback"
            );

            System.out.println(
                    "=============================================="
            );
        };
    }
}