package com.example.To.Do.List.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.To.Do.List.DTo.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(TaskAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> taskAlreadyPresentExceptionEntity(){
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.ALREADY_REPORTED.value());
		rs.setMessage("Task is Already Present");
		rs.setData("Task is Already Present");
		
		return new ResponseEntity<>(rs,HttpStatus.ALREADY_REPORTED);
	}
	
	@ExceptionHandler(TaskNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> taskNotFoundexception(){
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Task is not Present");
		rs.setData("Task is not Present");
		
		return new ResponseEntity<>(rs,HttpStatus.NOT_FOUND);
	}
	

}
