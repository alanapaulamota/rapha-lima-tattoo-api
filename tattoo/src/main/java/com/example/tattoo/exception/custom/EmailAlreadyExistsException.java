package com.example.tattoo.exception.custom;

public class EmailAlreadyExistsException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private final String email;

	public EmailAlreadyExistsException(String message, String email) {
		super(message);
		this.email = email;
	}

	public String getEmail() {
		return email;
	}
}
