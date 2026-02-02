package com.example.globalexceptionhandling.entity;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalValidator {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> f1(MethodArgumentNotValidException e){
		
			Map<String,String> errors=new HashMap<>();
			e.getBindingResult().getFieldErrors().forEach(( x)->{
				errors.put(x.getField(),x.getDefaultMessage());
			});
			return new ResponseEntity<>(errors,HttpStatus.BAD_REQUEST);
		
	}
		
		@ExceptionHandler(Exception.class)
	public ResponseEntity<String> f2(Exception e){
			
			return ResponseEntity.badRequest().body(e.getMessage());
			
	}
}
