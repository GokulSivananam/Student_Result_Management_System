// Subject class - stores subject information
public class Subject {
    private String subjectCode;
    private String subjectName;
    private int maxMarks;
    
    // Constructor
    public Subject(String subjectCode, String subjectName, int maxMarks) {
        this.subjectCode = subjectCode;
        this.subjectName = subjectName;
        this.maxMarks = maxMarks;
    }
    
    // Getter methods
    public String getSubjectCode() {
        return subjectCode;
    }
    
    public String getSubjectName() {
        return subjectName;
    }
    
    public int getMaxMarks() {
        return maxMarks;
    }
    
    // Setter methods
    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }
    
    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }
    
    public void setMaxMarks(int maxMarks) {
        this.maxMarks = maxMarks;
    }
    
    // Display subject info
    public void displaySubject() {
        System.out.println("Subject Code: " + subjectCode);
        System.out.println("Subject Name: " + subjectName);
        System.out.println("Max Marks: " + maxMarks);
    }
    
    // Convert to CSV format
    public String toCSV() {
        return subjectCode + "," + subjectName + "," + maxMarks;
    }
}