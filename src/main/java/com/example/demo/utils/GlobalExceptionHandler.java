package com.example.demo.utils;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.exceptions.BussinessException;

@RestControllerAdvice
public class GlobalExceptionHandler<T> {

	@ExceptionHandler(BussinessException.class)
	private ResponseEntity<ApiResponse<Object>> handleException(BussinessException ex){
		
	 return ResponseEntity.status(ex.getStatusCode())
			 .body(ApiResponse.error(ex.getMessage(), null));
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	private ResponseEntity<ApiResponse<Object>> handleMethodValidations(MethodArgumentNotValidException ex){
		
		Map<String, String> map=new HashMap<>();
		for(FieldError error:ex.getBindingResult().getFieldErrors()) {
			map.put(error.getField(), error.getDefaultMessage());
		}
		return  ResponseEntity.status(ex.getStatusCode()).body(ApiResponse.error("Validations failed",map));
	}
}
