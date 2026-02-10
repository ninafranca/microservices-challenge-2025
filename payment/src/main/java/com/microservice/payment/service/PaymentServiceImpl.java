package com.microservice.payment.service;

import com.microservice.payment.dto.Request.PaymentRequestDTO;
import com.microservice.payment.dto.Response.PaymentResponseDTO;
import com.microservice.payment.model.Payment;
import com.microservice.payment.repository.PaymentRepositoryImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepositoryImpl paymentRepository;

    public PaymentServiceImpl(PaymentRepositoryImpl paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Simulamos cache
    private static final Map<Long, String> POS_CACHE = Map.ofEntries(
            Map.entry(1L, "CABA"),
            Map.entry(2L, "GBA_1"),
            Map.entry(3L, "GBA_2"),
            Map.entry(4L, "Santa Fe"),
            Map.entry(5L, "Córdoba"),
            Map.entry(6L, "Misiones"),
            Map.entry(7L, "Salta"),
            Map.entry(8L, "Chubut"),
            Map.entry(9L, "Santa Cruz"),
            Map.entry(10L, "Catamarca")
    );

    public PaymentResponseDTO createPayment(PaymentRequestDTO requestDTO) {

        String posName = POS_CACHE.get(requestDTO.getPosId());

        if (posName == null) {
            throw new RuntimeException("Something went wrong");
        }

        Payment payment = Payment.builder()
                .amount(requestDTO.getAmount())
                .posId(requestDTO.getPosId())
                .posName(posName)
                .createdAt(LocalDateTime.now())
                .build();

        Payment saved = paymentRepository.save(payment);

        return new PaymentResponseDTO(
                saved.getId(),
                saved.getPosId(),
                saved.getPosName(),
                saved.getAmount(),
                saved.getCreatedAt()
        );
    }

    public PaymentResponseDTO getPaymentById(Long paymentId) {

        if (paymentId == null || paymentId <= 0) {
            throw new RuntimeException("Something went wrong");
        }

        return paymentRepository.findById(paymentId);

    }

}
