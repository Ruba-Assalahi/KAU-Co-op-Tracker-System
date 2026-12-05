import java.util.ArrayList;
import java.util.List;

public class TrainingDatabase {
    private final List<Opportunity> opportunities = new ArrayList<>();
    private final List<Application> applications = new ArrayList<>();

    //creats a new opportunity with an id
    public Opportunity saveOpportunityData(String title, String description, String location) {
        Opportunity opportunity = new Opportunity(opportunities.size() + 1,title,description,location);
        opportunities.add(opportunity);
        return opportunity;
    }

    //retun opportunities list
    public List<Opportunity> fetchOpportunitiesList() {
        return new ArrayList<>(opportunities);
    }

    //saves student applicaton
    public Application saveStudentApplication(Student student, Opportunity opportunity, String applicationData) {
        if (student == null || !opportunities.contains(opportunity)) {
            throw new IllegalArgumentException("Student or opportunity is invalid");
        }
        Application application = new Application(applications.size() + 1,student,opportunity,applicationData);
        applications.add(application);
        return application;
    }

    //update application status
    public void updateStatus(Application application, Application.ApplicationStatus status) {
        if (application == null || !applications.contains(application)) {
            throw new IllegalArgumentException("Application does not exist");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        application.setStatus(status);
        
    }
}
