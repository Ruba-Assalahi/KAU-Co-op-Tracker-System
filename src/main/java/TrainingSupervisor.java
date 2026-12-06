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

     private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    //getter
    public String getOrganization() { 
        return organization; 
    }
}
