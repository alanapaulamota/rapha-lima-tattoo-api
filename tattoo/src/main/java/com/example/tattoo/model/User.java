//package com.example.tattoo.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.Table;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Pattern;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Entity
//@Table(name = "usuarios")
//public class User {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//
//	@NotBlank
//	private String nome;
//
//	@NotBlank(message = "Telefone é obrigatório")
//	@Pattern(regexp = "\\(?\\d{2}\\)?\\d{4,5}-?\\d{4}", message = "Telefone inválido")
//	private String telefone;
//
//	@Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Email inválido")
//	@NotBlank(message = "O email é obrigatório")
//	private String email;
//
//	@NotNull(message = "O estado é obrigatório")
//	private Boolean estado;
//}