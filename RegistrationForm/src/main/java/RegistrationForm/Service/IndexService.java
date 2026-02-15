//package RegistrationForm.Service;
//
//import org.hibernate.search.mapper.orm.Search;
//import org.hibernate.search.mapper.orm.massindexing.MassIndexer;
//import org.hibernate.search.mapper.orm.session.SearchSession;
//import org.springframework.stereotype.Service;
//
//import RegistrationForm.model.Employee;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//
//@Service
//public class IndexService {
//    
//    @PersistenceContext
//    private EntityManager entityManager;
//    
//    public void rebuildIndex() throws InterruptedException {
//        SearchSession searchSession = Search.session(entityManager);
//        
//        MassIndexer indexer = searchSession.massIndexer(Employee.class)
//                .threadsToLoadObjects(7);
//        
//        indexer.startAndWait();
//    }
//}