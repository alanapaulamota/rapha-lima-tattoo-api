package com.example.tattoo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tattoo.model.Payment;
import com.example.tattoo.repository.PaymentRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    // GET ALL
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // GET BY ID
    public Payment getPaymentById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment não encontrado com id: " + id));
    }

    // CREATE
    public Payment createPayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // UPDATE
    public Payment updatePaymentById(Long id, Payment paymentAtualizado) {
        Payment existente = paymentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment não encontrado com id: " + id));

        existente.setValor(paymentAtualizado.getValor());
        existente.setDataPagamento(paymentAtualizado.getDataPagamento());
        existente.setMetodo(paymentAtualizado.getMetodo());
        existente.setStatusPagamento(paymentAtualizado.getStatusPagamento());

        return paymentRepository.save(existente);
    }

    // DELETE
    public void deletePaymentById(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new EntityNotFoundException("Payment não encontrado com id: " + id);
        }
        paymentRepository.deleteById(id);
    }
}
