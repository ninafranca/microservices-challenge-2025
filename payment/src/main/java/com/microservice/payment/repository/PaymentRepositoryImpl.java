package com.microservice.payment.repository;

import com.microservice.payment.model.Payment;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PaymentRepositoryImpl implements PaymentRepository {

    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Payment save(Payment payment) {
        payment.setId(idGenerator.getAndIncrement());
        payment.setAmount(payment.getAmount());
        payment.setPosId(payment.getPosId());
        payment.setCreatedAt(LocalDateTime.now());
        payment.setPosName(payment.getPosName());
        return payment;
    }

}

// Refactorizar cuando vea JPA
//public interface PaymentRepository extends JpaRepository<Payment, Long> {}
