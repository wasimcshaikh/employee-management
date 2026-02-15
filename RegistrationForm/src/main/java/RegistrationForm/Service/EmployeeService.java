package RegistrationForm.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import RegistrationForm.Repo.EmployeeRepo;
import RegistrationForm.model.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo empRepo;
    
    @Autowired
    private LuceneSearchService luceneService;

    public Employee addEmployee(Employee emp) {
        Employee addedEmployee = empRepo.save(emp);
        
        // Index in Lucene
        try {
            luceneService.indexEmployee(addedEmployee);
        } catch (Exception e) {
            System.err.println("Failed to index employee: " + e.getMessage());
        }
        
        return addedEmployee;
    }

    public List<Employee> getAllEmployees() {
        return empRepo.findAll();
    }

    public Employee getEmployeeById(Integer id) {
        Optional<Employee> emp = empRepo.findById(id);
        return emp.orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    public void deleteById(Integer id) {
        empRepo.deleteById(id);
        
        // Remove from Lucene index
        try {
            luceneService.deleteFromIndex(id);
        } catch (Exception e) {
            System.err.println("Failed to remove from index: " + e.getMessage());
        }
    }

    public Employee updateEmployee(Integer id, Employee updatedEmp) {
        Employee existingEmp = empRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        existingEmp.setName(updatedEmp.getName());
        existingEmp.setEmail(updatedEmp.getEmail());
        existingEmp.setDepartment(updatedEmp.getDepartment());
        existingEmp.setSalary(updatedEmp.getSalary());

        Employee saved = empRepo.save(existingEmp);
        
        // Re-index in Lucene
        try {
            luceneService.indexEmployee(saved);
        } catch (Exception e) {
            System.err.println("Failed to update index: " + e.getMessage());
        }
        
        return saved;
    }

    public List<Employee> getEmployeesWithPagination(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<Employee> employeePage = empRepo.findAll(pageable);
        return employeePage.getContent();
    }
}