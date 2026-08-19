package com.example.ptit_cntt4_it213_session06_exercise01.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransferRequestValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            validator = factory.getValidator();
        }
    }

    @Test
    void testValidTransferRequest() {
        TransferRequest request = new TransferRequest(
                "SENDER_123",
                "RECEIVER_456",
                "VCB",
                new BigDecimal("50000.00"),
                "Chuyen tien an trua"
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty(), "Valid request should not have violations");
    }

    @Test
    void testInvalidTransferRequest() {
        System.out.println("--- Bắt đầu Test Validation ---");
        
        TransferRequest request = new TransferRequest(
                "", // Blank sender
                "", // Blank receiver
                "INVALID_BANK", // Invalid bank code
                new BigDecimal("5000"), // Amount < 10000
                "A".repeat(300) // Description too long
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        
        assertFalse(violations.isEmpty(), "Invalid request should have violations");
        
        System.out.println("Số lượng lỗi validation: " + violations.size());
        for (ConstraintViolation<TransferRequest> violation : violations) {
            System.out.println("Property: " + violation.getPropertyPath() + " - Lỗi: " + violation.getMessage() + " - Giá trị sai: '" + violation.getInvalidValue() + "'");
        }
        
        System.out.println("--- Kết thúc Test Validation ---");
    }
}
