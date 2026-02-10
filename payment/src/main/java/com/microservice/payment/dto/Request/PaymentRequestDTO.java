package com.microservice.payment.dto.Request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequestDTO {

    @NotNull(message = "posId must not be null")
    @Positive(message = "posId must be higher than 0")
    private Long posId;
    @NotNull(message = "amount must not be null")
    @Positive(message = "amount must be higher than 0")
    private BigDecimal amount;

}
