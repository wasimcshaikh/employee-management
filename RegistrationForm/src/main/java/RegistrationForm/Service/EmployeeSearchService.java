//package RegistrationForm.Service;
//
//import java.util.List;
//
//import org.hibernate.Session;
//import org.hibernate.search.engine.search.query.SearchResult;
//import org.hibernate.search.mapper.orm.Search;
//import org.hibernate.search.mapper.orm.session.SearchSession;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import RegistrationForm.model.Employee;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//
//@Service
//public class EmployeeSearchService {
//    
//    @PersistenceContext
//    private Session entityManager;
//    
//    /**
//     * Full-text search across name, email, and department fields
//     */
//    @Transactional(readOnly = true)
//    public List<Employee> searchEmployees(String searchTerm) {
//        if (searchTerm == null || searchTerm.trim().isEmpty()) {
//            return List.of();
//        }
//        
//        SearchSession searchSession = Search.session(entityManager);  // ✅ No casting
//        
//        SearchResult<Employee> result = searchSession.search(Employee.class)
//                .where(f -> f.bool()
//                        .should(f.match()
//                                .field("name")
//                                .matching(searchTerm)
//                                .fuzzy(2))
//                        .should(f.match()
//                                .field("email")
//                                .matching(searchTerm))
//                        .should(f.match()
//                                .field("department")
//                                .matching(searchTerm)
//                                .fuzzy(1))
//                )
//                .fetchAll();
//        
//        return result.hits();
//    }
//    
//    /**
//     * Search with pagination
//     */
//    @Transactional(readOnly = true)
//    public List<Employee> searchEmployeesWithPagination(String searchTerm, int page, int size) {
//        if (searchTerm == null || searchTerm.trim().isEmpty()) {
//            return List.of();
//        }
//        
//        SearchSession searchSession = Search.session(entityManager);  // ✅ No casting
//        
//        SearchResult<Employee> result = searchSession.search(Employee.class)
//                .where(f -> f.bool()
//                        .should(f.match()
//                                .field("name")
//                                .matching(searchTerm)
//                                .fuzzy(2))
//                        .should(f.match()
//                                .field("email")
//                                .matching(searchTerm))
//                        .should(f.match()
//                                .field("department")
//                                .matching(searchTerm)
//                                .fuzzy(1))
//                )
//                .fetch(page * size, size);
//        
//        return result.hits();
//    }
//    
//    /**
//     * Wildcard search (supports partial matches)
//     */
//    @Transactional(readOnly = true)
//    public List<Employee> wildcardSearch(String searchTerm) {
//        if (searchTerm == null || searchTerm.trim().isEmpty()) {
//            return List.of();
//        }
//        
//        SearchSession searchSession = Search.session(entityManager);  // ✅ Correct
//        
//        String wildcardTerm = "*" + searchTerm.toLowerCase() + "*";
//        
//        SearchResult<Employee> result = searchSession.search(Employee.class)
//                .where(f -> f.bool()
//                        .should(f.wildcard()
//                                .field("name")
//                                .matching(wildcardTerm))
//                        .should(f.wildcard()
//                                .field("email")
//                                .matching(wildcardTerm))
//                        .should(f.wildcard()
//                                .field("department")
//                                .matching(wildcardTerm))
//                )
//                .fetchAll();
//        
//        return result.hits();
//    }
//}