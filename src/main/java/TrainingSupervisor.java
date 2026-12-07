public class TrainingSupervisor extends User{
    private String organization;
    private TrainingDatabase db;
    private Notification notificationHandler;
    
    //Constructor creates a new supervisor
    public TrainingSupervisor(int userID, String name, String email, String password,String organization, TrainingDatabase db) {
        super(userID, name, email, password);
        this.organization = organization;
        this.db = db;
        this.notificationHandler = new Notification(db);
    }
     //Add a training opportunity (title, description and location are required)
    public Opportunity postOpportunity(String title, String description, String location) {
        if (isBlank(title) || isBlank(description) || isBlank(location)) {
            throw new IllegalArgumentException("Title, description and location are required");
        }
        return db.saveOpportunityData(this, title, description, location);
    }
    //Accept or reject an application (set its status to Accepted or Rejected) and notify the student
    public Application setApplicationStatus(Application application, Application.ApplicationStatus status) {
        if (status != Application.ApplicationStatus.Accepted
                && status != Application.ApplicationStatus.Rejected) {
            throw new IllegalArgumentException("Status must be Accepted or Rejected");
        }
        db.updateStatus(application, status);
        notificationHandler.notifyStudent(application);
        return application;
    }

     private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    //getter
    public String getOrganization() { 
        return organization; 
    }
}
