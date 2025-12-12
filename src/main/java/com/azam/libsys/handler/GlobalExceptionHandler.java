package com.azam.libsys.handler;

import com.azam.libsys.exception.BookNotAvailableException;
import com.azam.libsys.exception.EmailAlreadyRegisteredException;
import com.azam.libsys.exception.EmailNotRegisteredException;
import com.azam.libsys.exception.NoBorrowRecordFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailAlreadyRegisteredException.class)
    public ResponseEntity<Object> handleEmailAlreadyRegistered(
            EmailAlreadyRegisteredException ex, WebRequest request) {

        
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.CONFLICT.value());
        body.put("error", "Registration not successful");
        body.put("message", ex.getMessage()); 
        body.put("path", request.getDescription(false).replace("uri=", ""));

        
        return new ResponseEntity<>(body, HttpStatus.CONFLICT);
    }
    
    @ExceptionHandler(EmailNotRegisteredException.class)
    public ResponseEntity<Object> handleEmailNotRegistered(
			EmailNotRegisteredException ex, WebRequest request) {

		
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now());
		body.put("status", HttpStatus.NOT_FOUND.value());
		body.put("error", "Email not found");
		body.put("message", ex.getMessage()); 
		body.put("path", request.getDescription(false).replace("uri=", ""));

		
		return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
	}
    
    @ExceptionHandler(BookNotAvailableException.class)
    public ResponseEntity<Object> handleBookNotAvailable(
			BookNotAvailableException ex, WebRequest request) {
    	
    			Map<String, Object> body = new LinkedHashMap<>();	
    			body.put("timestamp", LocalDateTime.now());
    			body.put("status", HttpStatus.BAD_REQUEST.value());
    				body.put("error", "Book not available");
    			body.put("message", ex.getMessage());
    			body.put("path", request.getDescription(false).replace("uri=", ""));
    			
    			return new ResponseEntity<>(body, HttpStatus.BAD_REQUEST);
    }
    
    @ExceptionHandler(NoBorrowRecordFoundException.class)
    public ResponseEntity<Object> handleNoBorrowRecordFound(
    					NoBorrowRecordFoundException ex, WebRequest request) {
		
				Map<String, Object> body = new LinkedHashMap<>();	
				body.put("timestamp", LocalDateTime.now());
				body.put("status", HttpStatus.NOT_FOUND.value());
					body.put("error", "No borrow record found");
				body.put("message", ex.getMessage());
				body.put("path", request.getDescription(false).replace("uri=", ""));
				
				return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
	}
    
}