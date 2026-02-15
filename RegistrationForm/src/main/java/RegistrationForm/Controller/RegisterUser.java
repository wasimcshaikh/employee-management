package RegistrationForm.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import RegistrationForm.DTO.LoginDTO;
import RegistrationForm.Service.RegisterService;
import RegistrationForm.model.User;

@RestController
@RequestMapping("/register")
@CrossOrigin(origins = "http://localhost:5173")
public class RegisterUser {
	
	@Autowired
	private RegisterService registerService ;

	@PostMapping("/add")
	public ResponseEntity<?> registerUser(@RequestBody User user)
	{
		
		if (user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new RuntimeException("Username cannot be null");
        }

		User registerUser1 = registerService.addUser(user);
		return ResponseEntity.ok(registerUser1);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> loginUser(@RequestBody LoginDTO user)
	{
		registerService.loginUser(user);
		return ResponseEntity.ok().body("Successfully logged in with user " + user.getUsername());
	}
	
	
	
}
