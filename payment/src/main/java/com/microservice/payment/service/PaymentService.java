package com.microservice.payment.service;

import com.microservice.payment.dto.Request.PaymentRequestDTO;
import com.microservice.payment.dto.Response.PaymentResponseDTO;

// Logica de negocio, spring crea una instancia
public interface PaymentService {

    PaymentResponseDTO getPaymentById(Long paymentId);

    PaymentResponseDTO createPayment(PaymentRequestDTO request);

}
