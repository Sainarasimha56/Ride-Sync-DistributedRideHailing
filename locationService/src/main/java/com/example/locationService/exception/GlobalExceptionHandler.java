package com.example.locationService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.locationService.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(UnIdentifiedLocation.class)
	public ResponseStructure<String> unIdentifiedLocationException() {
		ResponseStructure<String> res=new ResponseStructure<String>();
		res.setData("Location Not found");
		res.setMessage("No location with given details");
		res.setStatuscode(HttpStatus.NOT_FOUND.value());
		return res;
	}
	@ExceptionHandler(LocationNotIndiaException.class)
	public ResponseStructure<String> locationNotIndiaExceptionhandler() {
		ResponseStructure<String> res= new ResponseStructure<String>();
		res.setData("Location outside india");
		res.setMessage("No locations found in India. Please search for an Indian location.");
		res.setStatuscode(HttpStatus.EXPECTATION_FAILED.value());
		return res;
	}
	
}
