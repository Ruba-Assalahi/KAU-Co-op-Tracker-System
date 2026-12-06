public class Opportunity {
    //Defining the vairable for the Oppertunity class
    private int opportunityID;
    private TrainingSupervisor supervisor;
    private String title;
    private String description;
    private String location;
    //Constructor creats a new opportunity
    public Opportunity(int opportunityID, TrainingSupervisor supervisor, String title, String description, String location) {
        this.opportunityID = opportunityID;
        this.supervisor = supervisor;
        this.title = title;
        this.description = description;
        this.location = location;
    }
   //getters 
    public int getOpportunityID() { 
        return opportunityID; 
    }
    public TrainingSupervisor getSupervisor() {
        return supervisor;
    }
    public String getTitle() { 
        return title; 
    }
    public String getDescription() { 
        return description; 
    }
    public String getLocation() { 
        return location; 
    }
}
