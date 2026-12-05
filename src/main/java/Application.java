public class Application {
    //Defines possible statuses of an application
    public enum ApplicationStatus {
        Pending,
        Accepted,
        Rejected
    }
    private int applicationID;
    private String applicationData;
    private Student student;
    private  ApplicationStatus status;
    private Opportunity opportunity;

    //Initializes a new application
    public Application(int applicationID, Student student, Opportunity opportunity, String applicationData) {
        this.applicationID = applicationID;
        this.student = student;
        this.opportunity = opportunity;
        this.applicationData = applicationData;
        this.status = ApplicationStatus.Pending;   
    }

    //Getters
    public int getApplicationID() {
        return applicationID;
    }

    public Student getStudent() {
        return student;
    }

    public Opportunity getOpportunity() {
        return opportunity;
    }

    public String getApplicationData() {
        return applicationData;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    //Setter
    void setStatus(ApplicationStatus status) {
        this.status = status;
    }
}
