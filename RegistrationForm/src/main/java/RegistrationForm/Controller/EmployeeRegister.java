package RegistrationForm.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import RegistrationForm.Service.EmployeeService;
import RegistrationForm.Service.LuceneSearchService;
import RegistrationForm.model.Employee;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeRegister {
	
	@Autowired
	private EmployeeService empService;
	
	@Autowired
	private LuceneSearchService luceneService;
	
	// Register employee
	@PostMapping("/add")
	public ResponseEntity<?> registerEmployee(@RequestBody Employee emp) {
		Employee addedEmployee = empService.addEmployee(emp);
		return ResponseEntity.ok().body(addedEmployee);
	}
	
	// Find all records
	@GetMapping("/getAll")
	public ResponseEntity<?> getAllEmployees() {
		List<Employee> allEmp = empService.getAllEmployees();
		return ResponseEntity.ok().body(allEmp);
	}
	
	// Find by Id
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id) {
		Employee emp = empService.getEmployeeById(id);
		return ResponseEntity.ok().body(emp);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Integer id) {
		empService.deleteById(id);
		return ResponseEntity.ok().body("Employee deleted by Id");
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<Employee> updateEmployee(
	        @PathVariable Integer id,
	        @RequestBody Employee emp) {
		Employee updatedEmployee = empService.updateEmployee(id, emp);
		return ResponseEntity.ok(updatedEmployee);
	}
	
	// Pagination for displaying data
	@GetMapping("/paginated")
	public ResponseEntity<List<Employee>> getEmployeesWithPagination(
	        @RequestParam int page,
	        @RequestParam int size) {
		List<Employee> employees = empService.getEmployeesWithPagination(page, size);
		return ResponseEntity.ok(employees);
	}
	
	// ========== LUCENE SEARCH ENDPOINTS ==========
	
	/**
	 * Full-text search using Lucene
	 */
	@GetMapping("/search")
	public ResponseEntity<List<Employee>> searchEmployees(@RequestParam String query) {
		try {
			List<Employee> results = luceneService.searchEmployees(query);
			return ResponseEntity.ok(results);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new ArrayList<>());
		}
	}
	
	/**
	 * Search with pagination
	 */
	@GetMapping("/search/paginated")
	public ResponseEntity<List<Employee>> searchEmployeesWithPagination(
	        @RequestParam String query,
	        @RequestParam int page,
	        @RequestParam int size) {
		try {
			List<Employee> results = luceneService.searchEmployeesWithPagination(query, page, size);
			System.out.println("search paginated");
			return ResponseEntity.ok(results);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new ArrayList<>());
		}
	}
	
	/**
	 * Wildcard search (partial matches)
	 */
	@GetMapping("/search/wildcard")
	public ResponseEntity<List<Employee>> wildcardSearch(@RequestParam String query) {
		try {
			List<Employee> results = luceneService.wildcardSearch(query);
			return ResponseEntity.ok(results);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body(new ArrayList<>());
		}
	}
	
	/**
	 * Rebuild Lucene index (run this after adding initial data)
	 */
	@PostMapping("/reindex")
	public ResponseEntity<String> rebuildIndex() {
		try {
			luceneService.indexAllEmployees();
			return ResponseEntity.ok("Index rebuilt successfully");
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Failed to rebuild index: " + e.getMessage());
		}
	}
}