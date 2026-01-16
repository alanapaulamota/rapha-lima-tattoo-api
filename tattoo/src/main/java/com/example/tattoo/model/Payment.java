package com.example.tattoo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.tattoo.model.enums.Metodo;
import com.example.tattoo.model.enums.StatusPagamento;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Payment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Positive
	private BigDecimal valor;

	private LocalDateTime dataPagamento = LocalDateTime.now();

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Metodo metodo;

	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private StatusPagamento statusPagamento;

	@OneToOne
	@JoinColumn(name = "appointment_id", nullable = false)
	private Appointment appointment;
}
