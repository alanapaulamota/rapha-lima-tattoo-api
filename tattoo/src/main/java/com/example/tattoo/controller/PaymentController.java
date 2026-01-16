package com.example.tattoo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.tattoo.model.Payment;
import com.example.tattoo.service.PaymentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payments")
public class PaymentController {

	private final PaymentService paymentService;

	@PostMapping
	public Payment salvar(@Valid @RequestBody Payment payment) {
		return paymentService.createPayment(payment);

	}

	@GetMapping
	public List<Payment> buscarTodos() {
		return paymentService.getAllPayments();
	}

	@GetMapping("/{id}")
	public Payment buscarPorId(@PathVariable Long id) {
		return paymentService.getPaymentById(id);
	}

	@PutMapping("/{id}")
	public Payment atualizarPorId(@PathVariable Long id, @Valid @RequestBody Payment paymentAtualizado) {
		return paymentService.updatePaymentById(id, paymentAtualizado);
	}

	@DeleteMapping("/{id}")
	public void deletePaymentById(@PathVariable Long id) {
		paymentService.deletePaymentById(id);
	}

}
