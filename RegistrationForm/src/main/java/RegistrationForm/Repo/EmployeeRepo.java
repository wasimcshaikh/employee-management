package RegistrationForm.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import RegistrationForm.model.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

	 
}
