
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        TrainingDatabase db = new TrainingDatabase();
        ArrayList<TrainingSupervisor> supervisors = new ArrayList<>();
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<String[]> opportunityRows = new ArrayList<>();
        ArrayList<String[]> applicationRows = new ArrayList<>();
        ArrayList<String[]> decisionRows = new ArrayList<>();
        
        //read from input file
        File inputFile = new File("src/input.txt");
        Scanner input = new Scanner(inputFile);
        //while loop to loop over the input file, it will stop when there is no other line to read
        while (input.hasNextLine()) {
            String line = input.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
             // Creating an array to store the values from each line, "|" means that this is another value that should be stored in a different index
            String[] p = line.split("\\|");
            for (int i = 0; i < p.length; i++) {
                //remove extra spaces
                p[i] = p[i].trim();
            }
            if (p[0].equals("SUPERVISOR")) {
                TrainingSupervisor supervisor = null;
                if (complete(p, 5)) {
                    // when adding the supervisor, the ID from the file is a string so we need to make it int
                    supervisor = new TrainingSupervisor(Integer.parseInt(p[1]), p[2], p[3], p[4], p[5], db);
                    supervisors.add(supervisor);
                }
            } else if (p[0].equals("STUDENT")) {
                Student student = null;
                if (complete(p, 6)) {
                    // when adding the student, the ID and the studentID from the file are strings so we need to make it int
                    student = new Student(Integer.parseInt(p[1]), p[2], p[3], p[4], Integer.parseInt(p[5]), p[6], db);
                    students.add(student);
                }
            //Opportunity, applications and decisions will not be created unlike the supervisor and the student, we will create them using the methods ahead
            //so for now, we will save them as arrays in arraylists
            } else if (p[0].equals("OPPORTUNITY")) {
                opportunityRows.add(p);
            } else if (p[0].equals("APPLICATION")) {
                applicationRows.add(p);
            } else if (p[0].equals("DECISION")) {
                decisionRows.add(p);
            } else {
                System.out.println("Unknown line ignored: " + line);
            }
        }
        input.close();
        
        //write to output file
        File outputFile = new File("src/output.txt");
        PrintWriter output = new PrintWriter(outputFile);
        output.println("Added " + supervisors.size() + " supervisors and " + students.size() + " students.");
        
        //each functionality is written as helper method and called to write in the output file
        //Create an array list of oppertunities named posted it will point to the same arrayList the method postOpportunities will create
        ArrayList<Opportunity> posted = postOpportunities(supervisors, opportunityRows, output);
        viewOpportunities(students, output);
        
        ArrayList<Application> applications = applyForOpportunities(students, applicationRows, posted, output);
        reviewApplications(supervisors, decisionRows, applications, output);
        printNotifications(supervisors, students, output);
        output.close();
        System.out.println("Output written to src/output.txt");     
    }
    
    //helper method post opportunities
    static ArrayList<Opportunity> postOpportunities(ArrayList<TrainingSupervisor> supervisors,ArrayList<String[]> opportunityRows,PrintWriter output) {
        output.println("\n=== 1. Supervisors post opportunities ===");
        // create an array list that will save every succssefully added oppertunity
        ArrayList<Opportunity> posted = new ArrayList<>();
        
        // the for loop wil loop over evrey array in the array list
        for (String[] p : opportunityRows) {
            // We used the try and catch to get the error message from the postOpportunity method in the TrainingSupervisor class
            try {
                //convert the supervisorID to int so we can search for the supervisor
                int supervisorID = Integer.parseInt(p[1]);
                TrainingSupervisor supervisor = findSupervisor(supervisors, supervisorID);
                Opportunity o = supervisor.postOpportunity(field(p, 2), field(p, 3), field(p, 4));
                posted.add(o);
                output.println("  " + o.getOpportunityID() + "- " + o.getTitle() + " (" + supervisor.getOrganization() + ")");
            } catch (IllegalArgumentException e) {
                output.println(e.getMessage());
            } catch (NullPointerException e) {
                output.println("Supervisor is invalid");
            }
        }
        return posted;
    }

    //helper method view opportunities
    static void viewOpportunities(ArrayList<Student> students,PrintWriter output) {
        output.println("\n=== 2. Students view opportunities ===");
        
        // the for loop wil loop over every array in the array list
        for (Student s : students) {
            // create an arrayList called visible , this arrayList will take the output of the viewOpportunities from the student class which is an array of all the
            // visible opportunuties
            ArrayList<Opportunity> visible = new ArrayList<>(s.viewOpportunities());
            output.println(s.getName() + " sees "+ visible.size() + " opportunities:");
            //print all visible ooportunities
            for (Opportunity o : visible) {
                output.println("  " + o.getOpportunityID()+ "- " + o.getTitle()+ ", " + o.getDescription()+ ", " + o.getLocation());
            }
        }
    }

    //helper method apply for opportunities
    static ArrayList<Application> applyForOpportunities(ArrayList<Student> students,ArrayList<String[]> applicationRows,ArrayList<Opportunity> posted,PrintWriter output) {
        output.println("\n=== 3. Students apply for opportunities ===");
        // Creating an array list that  will save every succssefully added application
        ArrayList<Application> applications = new ArrayList<>();
        
        // the for loop wil loop over every array in the array list
        for (String[] p : applicationRows) {
            //convert the studentID to int so we can search for the student
            Student student = findStudent(students, Integer.parseInt(p[1]));
            // convert the Opportunity number that the student applied to ,to int 
            int number = Integer.parseInt(p[2]);
            //create an oopertunity object
            Opportunity opportunity = null;
            //check if the  opportunity number is in the right range ( to see if it exist or no) by comparing it to the opportunity araylist size
            if (number >= 1 && number <= posted.size()) {
                opportunity = posted.get(number - 1);
            }
            // We used the try and catch to get the error message from the applyForOpportunit  method from the student class
            try {
                Application a = student.applyForOpportunity(opportunity, field(p, 3));
                applications.add(a);
                output.println("Application " + a.getApplicationID() + ": " + student.getName() + " applied for " + opportunity.getTitle() + " [" + a.getStatus() + "]");
            } catch (IllegalArgumentException e) {
                output.println(e.getMessage());
            } catch (NullPointerException e) {
                output.println("Student is invalid");
            }
        }
        return applications;
    }

    //helper method review applications
    static void reviewApplications(ArrayList<TrainingSupervisor> supervisors, ArrayList<String[]> decisionRows,ArrayList<Application> applications,PrintWriter output) {
        output.println("\n=== 4. Supervisors review applications ===");
        
         // Creating an array list that  will save every succssefully added deceision the supervisor decided on the applications
        for (String[] p : decisionRows) {
            //convert the supervisorID to int
            TrainingSupervisor supervisor = findSupervisor(supervisors, Integer.parseInt(p[1]));
            //convert every application number to int
            int number = Integer.parseInt(p[2]);
            Application a = null;
            //check if the application number in the right range ( to see if it exist or not) by comparing it to the application araylist size
            if (number >= 1 && number <= applications.size()) {
                a = applications.get(number - 1);
            }
            // We used the try and catch to get the error message from the setApplicationStatus method from the TrainingSuperviso class
            try {
                
                Application.ApplicationStatus status = convertStatus(field(p, 3));
                supervisor.setApplicationStatus(a, status);
                output.println("Application " + a.getApplicationID() + " is now " + a.getStatus());
            } catch (IllegalArgumentException e) {
                output.println(e.getMessage());
            } catch (NullPointerException e) {
                output.println("Supervisor is invalid");
            }
        }
    }

    //helper method to convert string input to status values
    static Application.ApplicationStatus convertStatus(String value) {
        if ("Accepted".equals(value)) {
            return Application.ApplicationStatus.Accepted;
        } else if ("Rejected".equals(value)) {
            return Application.ApplicationStatus.Rejected;
        } else if (value == null) {
            return null;
        } else {
            throw new IllegalArgumentException("Invalid application status");
        }
    }

    //helper method print notifications
    static void printNotifications(ArrayList<TrainingSupervisor> supervisors, ArrayList<Student> students,PrintWriter output) {
        output.println("\n=== Notifications ===");
        for (TrainingSupervisor s : supervisors) {
            for (Notification n : s.getNotifications()) {
                output.println("[Supervisor " + s.getName()+ "] " + n.getMessage());
            }
        }
        for (Student s : students) {
            for (Notification n : s.getNotifications()) {
                output.println("[Student " + s.getName() + "] " + n.getMessage());
            }
        }
    }
  
    //helper method to find a supervisor by userID
    static TrainingSupervisor findSupervisor(ArrayList<TrainingSupervisor> list, int id) {
        for (TrainingSupervisor s : list) {
            if (s.getUserID() == id) {
                return s;
            }
        }
        return null;
    }

    //helper method to find a student by studentID
    static Student findStudent(ArrayList<Student> list, int id) {
        for (Student s : list) {
            if (s.getStudentID() == id) {
                return s;
            }
        }
        return null;
    }

    //helper method to set a field null if it is missing or empty
    static String field(String[] p, int i) {
        if (i >= p.length || p[i].isEmpty()) {
            return null;
        }
        return p[i];
    }
    
    //helper method to check that no fields is missing
    static boolean complete(String[] p, int last) {
    for (int i = 1; i <= last; i++) {
        if (field(p, i) == null) {
            return false;
        }
    }
    return true;
    }
}
