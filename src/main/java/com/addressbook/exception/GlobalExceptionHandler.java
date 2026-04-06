package com.addressbook.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DuplicateContactException.class)
	@ResponseStatus(HttpStatus.CONFLICT) // 409
	public String handleDuplicate(DuplicateContactException ex) {
		return ex.getMessage();
	}
}
