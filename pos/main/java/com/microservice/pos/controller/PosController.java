package com.microservice.pos.controller;

import com.microservice.payment.dto.Request.PaymentRequestDTO;
import com.microservice.payment.dto.Response.PaymentResponseDTO;
import com.microservice.payment.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PosController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> addPayment (@Valid @RequestBody PaymentRequestDTO requestDTO) {
        //paymentService.createPayment(requestDTO);
        return new ResponseEntity<>(paymentService.createPayment(requestDTO), HttpStatus.CREATED);
        //return ResponseEntity.status(HttpStatus.CREATED).build();
    }

}
