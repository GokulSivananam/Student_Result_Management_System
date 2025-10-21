// Student class - stores student information
public class Student {
    private String rollNo;
    private String name;
    
    // Constructor
    public Student(String rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    
    // Getter methods
    public String getRollNo() {
        return rollNo;
    }
    
    public String getName() {
        return name;
    }
    
    // Setter methods
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    // Display student info
    public void displayStudent() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
    
    // Convert to CSV format
    public String toCSV() {
        return rollNo + "," + name;
    }
}