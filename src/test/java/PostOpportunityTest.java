import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class PostOpportunityTest {
    private TrainingDatabase db;
    private TrainingSupervisor supervisor;
    private Student student;

    @Before
    public void setUp() {
        db = new TrainingDatabase();   // fresh in-memory database for every test
        supervisor = new TrainingSupervisor(1, "Sara", "sara@company.com", "pass", "TechCorp", db);
        student = new Student(2, "Ali", "ali@uni.edu", "pass", 1001, "Computer Science", db);
    }

    @Test
    public void savesOpportunityAndMakesItAvailable() {
        Opportunity posted = supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");

        assertEquals("Java Intern", posted.getTitle());
        assertEquals("Backend training", posted.getDescription());
        assertEquals("Jeddah", posted.getLocation());
        assertEquals(1, student.viewOpportunities().size());
    }

    @Test
    public void linksTheOpportunityToItsSupervisor() {
        Opportunity posted = supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");

        assertEquals(supervisor, posted.getSupervisor());
    }

    @Test(expected = IllegalArgumentException.class)
    public void missingTitleIsRejected() {
        Opportunity posted = supervisor.postOpportunity("", "Backend training", "Jeddah");
    }

    @Test(expected = IllegalArgumentException.class)
    public void missingDescriptionIsRejected() {
        Opportunity posted = supervisor.postOpportunity("Java Intern", null, "Jeddah");
    }

    @Test(expected = IllegalArgumentException.class)
    public void missingLocationIsRejected() {
        Opportunity posted = supervisor.postOpportunity("Java Intern", "Backend training", " ");
    }
    
    @Test
    public void opportunityIsNotSavedWhenTitleIsMissing() {
        try {
            supervisor.postOpportunity("", "Backend training", "Jeddah");
        } catch (IllegalArgumentException e) {
        // Expected exception
        }
        assertTrue(student.viewOpportunities().isEmpty());
    }

   @Test
    public void opportunityIsNotSavedWhenDescriptionIsMissing() {
        try {
            supervisor.postOpportunity("Java Intern", null, "Jeddah");
        } catch (IllegalArgumentException e) {
        // Expected exception
        }
        assertTrue(student.viewOpportunities().isEmpty());
    }

    @Test
    public void opportunityIsNotSavedWhenLocationIsMissing() {
        try {
            supervisor.postOpportunity("Java Intern", "Backend training", " ");
        } catch (IllegalArgumentException e) {
        // Expected exception
        }
        assertTrue(student.viewOpportunities().isEmpty());
    }
}
