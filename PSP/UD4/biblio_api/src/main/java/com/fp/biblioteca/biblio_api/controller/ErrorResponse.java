package com.fp.biblioteca.biblio_api.controller;

public class ErrorResponse {
 
	private String message;
	
	public ErrorResponse(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
}