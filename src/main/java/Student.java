import java.util.List;
public class Student extends User{
    private int studentID;
    private String major;
    private TrainingDatabase db;
    private Notification notificationHandler;
    //constroctor
    public Student(int userID, String name, String email, String password,int studentID, String major, TrainingDatabase db) {
        super(userID, name, email, password);
        this.studentID = studentID;
        this.major = major;
        this.db = db;
        this.notificationHandler = new Notification(db);
    }
    //Method view opportunities
     public List<Opportunity> viewOpportunities() {
        return db.fetchOpportunitiesList();
    }
    //getters
    public int getStudentID() { 
        return studentID; 
    }
    public String getMajor() {
        return major; 
    }
}
