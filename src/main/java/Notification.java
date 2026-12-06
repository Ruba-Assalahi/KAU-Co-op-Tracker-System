public class Notification {
    //Defining The vairables for the Notification Class
    private int notificationID;
    private int recipientID;
    private int applicationID;
    private String message;
    private TrainingDatabase db;

    public Notification(TrainingDatabase db) {
        this.db = db;
    }

    public Notification(int notificationID, int recipientID, int applicationID, String message) {
        this.notificationID = notificationID;
        this.recipientID = recipientID;
        this.applicationID = applicationID;
        this.message = message;
    }

    //notifies the training supervisor that a student applied
    public Notification notifySupervisor(Application application) {
        TrainingSupervisor supervisor = application.getOpportunity().getSupervisor();
        String message = "New application #" + application.getApplicationID() + " from "
            + application.getStudent().getName() + " for \"" + application.getOpportunity().getTitle() + "\"";
        Notification notification = db.saveNotification(supervisor.getUserID(), application.getApplicationID(), message);
        supervisor.receiveNotification(notification);
        return notification;
    }

    //notifies the student that the application status was updated
    public Notification notifyStudent(Application application) {
        Student student = application.getStudent();
        String message = "Your application #" + application.getApplicationID() + " for \""
            + application.getOpportunity().getTitle() + "\" was " + application.getStatus();
        Notification notification = db.saveNotification(student.getUserID(), application.getApplicationID(), message);
        student.receiveNotification(notification);
        return notification;
    }

    //getters
    public int getNotificationID() {
        return notificationID;
    }

    public int getRecipientID() {
        return recipientID;
    }

    public int getApplicationID() {
        return applicationID;
    }

    public String getMessage() {
        return message;
    }
}