import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class ViewOpportunitiesTest {
    private TrainingDatabase db;
    private TrainingSupervisor supervisor;
    private Student student;

    @Before
    public void setUp() {
        db = new TrainingDatabase();   // fresh in-memory database for every test
        supervisor = new TrainingSupervisor(1, "Sara", "sara@company.com", "pass", "TechCorp", db);
        student = new Student(2, "Ali", "ali@uni.edu", "pass", 1001, "Computer Science", db);
    }
    // Test number of opportunities
    @Test
    public void returnsOpportunities() {
        supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
        supervisor.postOpportunity("Data Intern", "Data analysis training", "Riyadh");

        List<Opportunity> result = student.viewOpportunities();
        assertEquals(2, result.size());
    }
    // Test opportunity titles
    @Test
    public void returnsTitle() {
        supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
        supervisor.postOpportunity("Data Intern", "Data analysis training", "Riyadh");

        List<Opportunity> result = student.viewOpportunities();
        assertEquals("Java Intern", result.get(0).getTitle());
        assertEquals("Data Intern", result.get(1).getTitle());
    }
    // Test opportunity descriptions
    @Test
    public void returnsDescription() {
        supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
        supervisor.postOpportunity("Data Intern", "Data analysis training", "Riyadh");

        List<Opportunity> result = student.viewOpportunities();
        assertEquals("Backend training", result.get(0).getDescription());
        assertEquals("Data analysis training", result.get(1).getDescription());
    }
    // Test opportunity locations
    @Test
    public void returnsLocation() {
        supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
        supervisor.postOpportunity("Data Intern", "Data analysis training", "Riyadh");

        List<Opportunity> result = student.viewOpportunities();
        assertEquals("Jeddah", result.get(0).getLocation());
        assertEquals("Riyadh", result.get(1).getLocation());
    }
    // Test empty list
    @Test
    public void returnsEmptyList() {
              List<Opportunity> result = student.viewOpportunities();
             assertTrue(result.isEmpty());
    }   
}
