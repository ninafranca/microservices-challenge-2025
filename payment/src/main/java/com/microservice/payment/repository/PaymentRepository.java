package com.microservice.payment.repository;

import com.microservice.payment.model.Payment;

public interface PaymentRepository {

    //Optional<Payment> findById(Long paymentId);

    Payment save(Payment payment);

}
