import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.List;

public class SetAppliactionStatusTest {
    private TrainingDatabase db;
    private TrainingSupervisor supervisor;
    private Student student;
    private Application application;

    @Before
    public void setUp() {
        db = new TrainingDatabase();   // fresh in-memory database for every test
        supervisor = new TrainingSupervisor(1, "Sara", "sara@company.com", "pass", "TechCorp", db);
        student = new Student(2, "Ali", "ali@uni.edu", "pass", 1001, "Computer Science", db);
        Opportunity opportunity = supervisor.postOpportunity("Java Intern", "Backend training", "Jeddah");
        application = student.applyForOpportunity(opportunity, "My CV");
    }

    @Test
    public void acceptsApplication() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Accepted);

        assertEquals(Application.ApplicationStatus.Accepted, application.getStatus());
    }

    @Test
    public void rejectsApplication() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Rejected);

        assertEquals(Application.ApplicationStatus.Rejected, application.getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void pendingStatusTest() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Pending);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nullStatusTest() {
        supervisor.setApplicationStatus(application, null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void withoutApplicationTest() {
        supervisor.setApplicationStatus(null, Application.ApplicationStatus.Accepted);
    }

    // ---------- Notify the student ----------

    @Test
    public void acceptedNotification() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Accepted);

        assertEquals(1, student.getNotifications().size());
        Notification notification = student.getNotifications().get(0);
        assertEquals(application.getApplicationID(), notification.getApplicationID());
        assertEquals(student.getUserID(), notification.getRecipientID());
        assertTrue(notification.getMessage().contains("Accepted"));
    }

    @Test
    public void rejectedNotification() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Rejected);

        assertEquals(1, student.getNotifications().size());
        Notification notification = student.getNotifications().get(0);
        assertEquals(application.getApplicationID(), notification.getApplicationID());
        assertEquals(student.getUserID(), notification.getRecipientID());
        assertTrue(notification.getMessage().contains("Rejected"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void invalidStatus() {
        supervisor.setApplicationStatus(application, Application.ApplicationStatus.Pending);
    }
}
