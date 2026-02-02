package com.microservice.payment.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestResponseDTO {

    private Long posId;
    private String posName;
    private BigDecimal amount;
    private LocalDateTime createdAt;

}
