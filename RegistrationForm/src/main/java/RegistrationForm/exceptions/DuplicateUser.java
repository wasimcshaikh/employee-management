package RegistrationForm.exceptions;

public class DuplicateUser extends RuntimeException {

	
	public DuplicateUser(String message) {
        super(message);
    }
	
}
