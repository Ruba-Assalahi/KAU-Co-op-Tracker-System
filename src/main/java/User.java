import java.util.ArrayList;
import java.util.List;
public abstract class User {
    //Defining The vairables for the User Class
    private int userID;
    private String name;
    private String email;
    private String password;
    private final List<Notification> notifications = new ArrayList<>();

    public User(int userID, String name, String email, String password) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
    }
    public void receiveNotification(Notification notification) {
        notifications.add(notification);
    }

    //getters
    public int getUserID() {
        return userID; 
    }
    public String getName() {
        return name; 
    }
    public String getEmail() {
        return email; 
    }
    public List<Notification> getNotifications() {
        return new ArrayList<>(notifications);
    }
}
