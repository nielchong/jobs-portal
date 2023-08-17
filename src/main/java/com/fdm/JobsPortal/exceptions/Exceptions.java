//package com.fdm.JobsPortal.exceptions;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//@ControllerAdvice
//public class Exceptions {
//
//	 @ExceptionHandler(Exception.class)
//	    public String methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException manve, Model model) {
//	        
//	        model.addAttribute("errorMessage",manve.getMessage());
//	        return "company_registration_form";
//	    }
//	
//}
