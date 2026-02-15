package RegistrationForm.Service;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.StringField;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.index.Term;
import org.apache.lucene.queryparser.classic.MultiFieldQueryParser;
import org.apache.lucene.search.FuzzyQuery;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.ScoreDoc;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.search.BooleanQuery;
import org.apache.lucene.search.BooleanClause;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import RegistrationForm.Repo.EmployeeRepo;
import RegistrationForm.model.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class LuceneSearchService {
    
    private static final String INDEX_DIR = "./lucene/indexes";
    private Directory directory;
    private StandardAnalyzer analyzer;
    
    @Autowired
    private EmployeeRepo employeeRepo;
    
    @PostConstruct
    public void init() throws IOException {
        this.directory = FSDirectory.open(Paths.get(INDEX_DIR));
        this.analyzer = new StandardAnalyzer();
    }
    
    @PreDestroy
    public void cleanup() throws IOException {
        if (directory != null) {
            directory.close();
        }
        if (analyzer != null) {
            analyzer.close();
        }
    }
    
    /**
     * Index a single employee
     */
    public void indexEmployee(Employee employee) throws IOException {
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        config.setOpenMode(IndexWriterConfig.OpenMode.CREATE_OR_APPEND);
        
        try (IndexWriter writer = new IndexWriter(directory, config)) {
            Document doc = createDocument(employee);
            
            // Update or add document
            writer.updateDocument(new Term("id", employee.getId().toString()), doc);
            writer.commit();
        }
    }
    
    /**
     * Index all employees
     */
    public void indexAllEmployees() throws IOException {
        List<Employee> employees = employeeRepo.findAll();
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        config.setOpenMode(IndexWriterConfig.OpenMode.CREATE);
        
        try (IndexWriter writer = new IndexWriter(directory, config)) {
            for (Employee employee : employees) {
                Document doc = createDocument(employee);
                writer.addDocument(doc);
            }
            writer.commit();
        }
    }
    
    /**
     * Create Lucene document from Employee
     */
    private Document createDocument(Employee employee) {
        Document doc = new Document();
        
        doc.add(new StringField("id", employee.getId().toString(), Field.Store.YES));
        doc.add(new TextField("name", employee.getName() != null ? employee.getName() : "", Field.Store.YES));
        doc.add(new TextField("email", employee.getEmail() != null ? employee.getEmail() : "", Field.Store.YES));
        doc.add(new TextField("department", employee.getDepartment() != null ? employee.getDepartment() : "", Field.Store.YES));
        doc.add(new StringField("salary", employee.getSalary() != null ? employee.getSalary() : "", Field.Store.YES));
        
        return doc;
    }
    
    /**
     * Search employees with fuzzy matching
     */
    public List<Employee> searchEmployees(String searchTerm) throws Exception {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Employee> results = new ArrayList<>();
        
        try (DirectoryReader reader = DirectoryReader.open(directory)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            
            // Create fuzzy queries for each field
            BooleanQuery.Builder booleanQuery = new BooleanQuery.Builder();
            
            // Add fuzzy query for name
            Term nameTerm = new Term("name", searchTerm.toLowerCase());
            FuzzyQuery nameQuery = new FuzzyQuery(nameTerm, 2); // Allow 2 edits
            booleanQuery.add(nameQuery, BooleanClause.Occur.SHOULD);
            
            // Add fuzzy query for email
            Term emailTerm = new Term("email", searchTerm.toLowerCase());
            FuzzyQuery emailQuery = new FuzzyQuery(emailTerm, 1); // Allow 1 edit
            booleanQuery.add(emailQuery, BooleanClause.Occur.SHOULD);
            
            // Add fuzzy query for department
            Term deptTerm = new Term("department", searchTerm.toLowerCase());
            FuzzyQuery deptQuery = new FuzzyQuery(deptTerm, 1); // Allow 1 edit
            booleanQuery.add(deptQuery, BooleanClause.Occur.SHOULD);
            
            TopDocs topDocs = searcher.search(booleanQuery.build(), 100);
            
            for (ScoreDoc scoreDoc : topDocs.scoreDocs) {
                Document doc = searcher.doc(scoreDoc.doc);
                Integer id = Integer.parseInt(doc.get("id"));
                
                // Fetch from database
                employeeRepo.findById(id).ifPresent(results::add);
            }
        }
        
        return results;
    }
    
    /**
     * Search with pagination
     */
    public List<Employee> searchEmployeesWithPagination(String searchTerm, int page, int size) throws Exception {
        List<Employee> allResults = searchEmployees(searchTerm);
        
        int start = page * size;
        int end = Math.min(start + size, allResults.size());
        
        if (start >= allResults.size()) {
            return new ArrayList<>();
        }
        
        return allResults.subList(start, end);
    }
    
    /**
     * Wildcard search (supports partial matches)
     */
    public List<Employee> wildcardSearch(String searchTerm) throws Exception {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        List<Employee> results = new ArrayList<>();
        
        try (DirectoryReader reader = DirectoryReader.open(directory)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            
            // Use MultiFieldQueryParser for wildcard search
            String[] fields = {"name", "email", "department"};
            MultiFieldQueryParser parser = new MultiFieldQueryParser(fields, analyzer);
            
            String wildcardQuery = "*" + searchTerm + "*";
            Query query = parser.parse(wildcardQuery);
            
            TopDocs topDocs = searcher.search(query, 100);
            
            for (ScoreDoc scoreDoc : topDocs.scoreDocs) {
                Document doc = searcher.doc(scoreDoc.doc);
                Integer id = Integer.parseInt(doc.get("id"));
                
                // Fetch from database
                employeeRepo.findById(id).ifPresent(results::add);
            }
        }
        
        return results;
    }
    
    /**
     * Delete from index
     */
    public void deleteFromIndex(Integer employeeId) throws IOException {
        IndexWriterConfig config = new IndexWriterConfig(analyzer);
        config.setOpenMode(IndexWriterConfig.OpenMode.CREATE_OR_APPEND);
        
        try (IndexWriter writer = new IndexWriter(directory, config)) {
            writer.deleteDocuments(new Term("id", employeeId.toString()));
            writer.commit();
        }
    }
}