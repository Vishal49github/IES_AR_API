package com.vishalit.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler {

	@ExceptionHandler(value = SsaWebException.class)
	public ResponseEntity<AppException> handleSsaWebEx(SsaWebException ex){
		
		AppException appExe = new AppException();
		appExe.setExCode("EX001");
		appExe.setExDesc(ex.getMessage());
		
		return new ResponseEntity<AppException>(appExe,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
