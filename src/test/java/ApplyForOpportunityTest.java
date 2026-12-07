import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class ApplyForOpportunityTest {
    private TrainingDatabase db;
    private TrainingSupervisor supervisor;
    private Student student;
    private Opportunity opportunity;

    @Before
    public void setUp() {
        db = new TrainingDatabase(); 
        supervisor = new TrainingSupervisor(1, "Sara", "sara@company.com", "pass", "TechCorp", db);
        student = new Student(2, "Ali", "ali@uni.edu", "pass", 1001, "Computer Science", db);
        opportunity = supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
    }
    
    //test a seccussfully saved application
    @Test
    public void savesApplicationWithPendingStatus() {
        Application application = student.applyForOpportunity(opportunity, "My CV");

        assertEquals("My CV", application.getApplicationData());
        assertEquals(Application.ApplicationStatus.Pending, application.getStatus());
        assertEquals(opportunity, application.getOpportunity());
        assertEquals(student, application.getStudent());
    }
    //test applying for a null opportunity
    @Test(expected = IllegalArgumentException.class)
    public void nullOpportunity() {
        student.applyForOpportunity(null, "My CV");
    }
    //test applying with an empty application data
    @Test(expected = IllegalArgumentException.class)
    public void emptyApplicationData() {
        student.applyForOpportunity(opportunity, "");
    }
    //test applying with a null application data
    @Test(expected = IllegalArgumentException.class)
    public void nullApplicationData() {
        student.applyForOpportunity(opportunity, null);
    }
    //test applying for an opportunity not posted by the supervisor(not saved in the Database)
    @Test(expected = IllegalArgumentException.class)
    public void opportunityNotInTheDatabase() {
        Opportunity unknown = new Opportunity(99, supervisor, "Ghost", "Not saved", "Nowhere");
        student.applyForOpportunity(unknown, "My CV");
    }
    //test that the supervisor seccussfully recived the student application notification
    @Test
    public void notifiesTheSupervisorWhoPostedTheOpportunity() {
        Application application = student.applyForOpportunity(opportunity, "My CV");

        assertEquals(1, supervisor.getNotifications().size());
        Notification notification = supervisor.getNotifications().get(0);
        assertEquals(application.getApplicationID(), notification.getApplicationID());
        assertEquals(supervisor.getUserID(), notification.getRecipientID());
        assertTrue(notification.getMessage().contains("Ali"));
        assertTrue(notification.getMessage().contains("Java Intern"));
    }
    //test that application notification is not sent for a failed application
    @Test
    public void failedApplicationDoesNotNotifyTheSupervisor() {
        try {
            student.applyForOpportunity(opportunity, "");
        } catch (IllegalArgumentException e) {
        }
        assertTrue(supervisor.getNotifications().isEmpty());
    }
}
