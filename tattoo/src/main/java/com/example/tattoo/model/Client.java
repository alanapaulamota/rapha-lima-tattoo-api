package com.example.tattoo.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	private String nome;

	@NotBlank(message = "Telefone é obrigatório")
	@Pattern(regexp = "\\d{10,11}", message = "Telefone deve ter 10 ou 11 dígitos")
	private String telefone;

	@NotBlank
	@Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Email inválido")
	private String email;

	private LocalDateTime dataHora;

	@PrePersist
	public void prePersist() {
		this.dataHora = LocalDateTime.now();
	}

//	@OneToOne
//	@JoinColumn(name = "address_id", nullable = false)
//	private Address address;
//
//	@OneToOne
//	@JoinColumn(name = "user_id", nullable = false)
//	private User user;

}
