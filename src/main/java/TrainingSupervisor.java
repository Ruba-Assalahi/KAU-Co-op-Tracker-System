public class TrainingSupervisor extends User{
    private String organization;
    private TrainingDatabase db;
    
    //Constructor creates a new supervisor
    public TrainingSupervisor(int userID, String name, String email, String password,String organization, TrainingDatabase db) {
        super(userID, name, email, password);
        this.organization = organization;
        this.db = db;
    }

    //getter
    public String getOrganization() { 
        return organization; 
    }
}
