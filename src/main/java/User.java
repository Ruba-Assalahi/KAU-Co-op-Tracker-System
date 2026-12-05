public abstract class User {
    //Defining The vairables for the User Class
    private int userID;
    private String name;
    private String email;
    private String password;

    public User(int userID, String name, String email, String password) {
        this.userID = userID;
        this.name = name;
        this.email = email;
        this.password = password;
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

}
