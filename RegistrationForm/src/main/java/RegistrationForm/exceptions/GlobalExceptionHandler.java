package RegistrationForm.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler  {
	
	
	
	
	@ExceptionHandler(DuplicateUser.class)
	public ResponseEntity<?> userAlreadyExist(DuplicateUser ex)
	{
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(InvalidCredentials.class)
	public ResponseEntity<?> invalidLoginCredentials(InvalidCredentials ex)
	{
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	@ExceptionHandler(InvalidUsername.class)
	public ResponseEntity<?> invalidUsername(InvalidUsername ex)
	{
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	 
	@ExceptionHandler(InvalidPassword.class)
	public ResponseEntity<?> invalidPassword(InvalidPassword ex)
	{
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
	
	
	
	
}
