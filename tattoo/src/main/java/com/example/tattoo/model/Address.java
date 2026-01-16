//package com.example.tattoo.model;
//
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Pattern;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Entity
//public class Address {
//
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
//
//	@NotBlank
//	private String rua;
//
//	@Pattern(regexp = "\\d+", message = "Número deve conter apenas dígitos")
//	private String numero;
//
//	@NotBlank
//	private String bairro;
//
//	@NotBlank
//	private String cidade;
//
//	@NotBlank
//	@Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP inválido. Use 12345-678 ou 12345678")
//	private String cep;
//
//}