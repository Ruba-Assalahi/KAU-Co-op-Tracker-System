public class Opportunity {
    private int opportunityID;
    private String title;
    private String description;
    private String location;

    public Opportunity(int opportunityID, String title, String description, String location) {
        this.opportunityID = opportunityID;
        this.title = title;
        this.description = description;
        this.location = location;
    }

    public int getOpportunityID() { 
        return opportunityID; 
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
