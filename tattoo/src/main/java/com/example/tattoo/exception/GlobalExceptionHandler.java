package com.example.tattoo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.tattoo.exception.custom.EmailAlreadyExistsException;
import com.example.tattoo.exception.custom.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// Captura erros de validação (@Valid)
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
		Map<String, String> erros = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(erro -> {
			erros.put(erro.getField(), erro.getDefaultMessage());
		});
		return ResponseEntity.badRequest().body(erros);
	}

	// Captura JSON inválido ou corpo da requisição mal formado
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, String>> handleInvalidJson(HttpMessageNotReadableException ex) {
		Map<String, String> erros = new HashMap<>();
		erros.put("corpo", "O corpo da requisição está inválido ou faltando campos obrigatórios");
		return ResponseEntity.badRequest().body(erros);
	}

	// Captura entidades não encontradas (Client, Appointment, Payment, Tattoo,
	// Address, User)
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleResourceNotFound(ResourceNotFoundException ex) {
		Map<String, String> erros = new HashMap<>();
		erros.put("erro", ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erros);
	}

	// Captura qualquer outro erro inesperado (500)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
		Map<String, String> erros = new HashMap<>();
		erros.put("erro", "Ocorreu um erro inesperado: " + ex.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erros);
	}

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<Map<String, String>> handleEmailAlreadyExists(EmailAlreadyExistsException ex) {

		Map<String, String> erros = new HashMap<>();
		erros.put("email", ex.getMessage());

		return ResponseEntity.badRequest().body(erros);
	}
}
