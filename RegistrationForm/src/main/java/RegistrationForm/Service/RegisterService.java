package RegistrationForm.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import RegistrationForm.DTO.LoginDTO;
import RegistrationForm.Repo.RegisterUserRepo;
import RegistrationForm.exceptions.DuplicateUser;
import RegistrationForm.exceptions.InvalidCredentials;
import RegistrationForm.exceptions.InvalidPassword;
import RegistrationForm.exceptions.InvalidUsername;
import RegistrationForm.model.User;

@Service
public class RegisterService {

	@Autowired
	private RegisterUserRepo registerUserRepo ;
	
	
	public User addUser(User user)
	{
		
		boolean alreadyExist = false ;
		User existed = registerUserRepo.findByUsername(user.getUsername());

		
		if(existed!=null)
		{
			alreadyExist=true ;
		}
		
		if(!alreadyExist)
		{
			registerUserRepo.save(user);
		}
		
		else 
		{
			throw new DuplicateUser("User already exist");
		}
		
		return user ;
	}
	
	public User loginUser(LoginDTO user)
	{
		 if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
		        throw new InvalidUsername("Username cannot be empty");
		    }

		    // 2️ Password empty check
		    if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
		        throw new InvalidPassword("Password cannot be empty");
		    }

		    // 3️ Check username existence
		    User existingUser = registerUserRepo.findByUsername(user.getUsername());

		    if (existingUser == null) {
		        throw new InvalidUsername("Invalid username");
		    }

		    // 4️ Check password match
		    if (!existingUser.getPassword().equals(user.getPassword())) {
		        throw new InvalidPassword("Invalid password");
		    }

		    return existingUser;
	}
}
