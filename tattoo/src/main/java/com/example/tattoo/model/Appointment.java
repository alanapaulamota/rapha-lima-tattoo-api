package com.example.tattoo.model;

import java.time.LocalDateTime;

import com.example.tattoo.model.enums.StatusAppointment;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Appointment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "Data e hora são obrigatórias")
	private LocalDateTime dataHora;

	private String descricao;

	@NotNull(message = "Status é obrigatório")
	@Enumerated(EnumType.STRING)
	private StatusAppointment status;

	@ManyToOne
	@JoinColumn(name = "client_id", nullable = false)
	private Client client;

	@ManyToOne
	@JoinColumn(name = "tattoo_id", nullable = false)
	private Tattoo tattoo;

//	@OneToOne
//	@JoinColumn(name = "address_id", nullable = false)
//	private Address address;

}
