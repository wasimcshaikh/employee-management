package RegistrationForm.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import RegistrationForm.model.User;

@Repository
public interface RegisterUserRepo extends JpaRepository<User, String> {
	
	User findByUsername(String username) ;
	
	User findByUsernameAndPassword(String username , String password);

}
