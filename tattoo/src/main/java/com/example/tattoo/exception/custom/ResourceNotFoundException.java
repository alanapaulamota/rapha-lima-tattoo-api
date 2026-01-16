package com.example.tattoo.exception.custom;

public class ResourceNotFoundException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public ResourceNotFoundException(String mensagem, Long id) {
		super(mensagem);
	}
}
