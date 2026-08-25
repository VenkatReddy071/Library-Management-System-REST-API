package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

public class BussinessException extends RuntimeException {

	private int httpStatusCode;
	
	public BussinessException(String message,int i) {
		
		super(message);
		this.httpStatusCode=i;
	}
	
	public int getStatusCode() {
		return this.httpStatusCode;
	}
}
