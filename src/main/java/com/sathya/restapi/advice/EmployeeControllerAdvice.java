package com.sathya.restapi.advice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.exception.EmployeeNotFoundException;
import com.sathya.restapi.exception.IllegalDepartmentException;
import com.sathya.restapi.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	
	public ResponseEntity<APIErrorResponse> handleException(EmployeeNotFoundException ex){
		
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
							 .header("No Info", "Data not found")
							 .body(apiErrorResponse);
		
	}
	
	 @ExceptionHandler(IllegalDepartmentException.class)
	    public ResponseEntity<APIErrorResponse> handleException(IllegalDepartmentException ex) {
	        APIErrorResponse apiErrorResponse = new APIErrorResponse();
	        apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
	        apiErrorResponse.setDateTime(LocalDateTime.now());
	        apiErrorResponse.setMessage(ex.getMessage());

	        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                             .header("Invalid Dept", "Department is not allowed")
	                             .body(apiErrorResponse);
	    }
	
	 
	 @ExceptionHandler(MethodArgumentNotValidException.class)
	 public ResponseEntity<Map<String, String>> handleException(MethodArgumentNotValidException ex){
		 
		 Map<String, String> errorMessage = new HashMap<>();
		 
		 ex.getBindingResult()
		   .getAllErrors()
		   .forEach(error -> {
			   String fieldName = ((FieldError)error).getField();
			   String message = error.getDefaultMessage();
			    
		   	errorMessage.put(fieldName, message);
	 }
				   );
		 
		 return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				 			  .header("Error Info", "Enter valid data")
				 			  .body(errorMessage);
	 }
	
	

}
