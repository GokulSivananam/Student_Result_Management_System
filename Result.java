// Result class - stores student marks for subjects
public class Result {
    private String rollNo;
    private String subjectCode;
    private int marksObtained;
    private String grade;
    
    // Constructor
    public Result(String rollNo, String subjectCode, int marksObtained) {
        this.rollNo = rollNo;
        this.subjectCode = subjectCode;
        this.marksObtained = marksObtained;
        this.grade = calculateGrade(marksObtained);
    }
    
    // Calculate grade based on marks
    private String calculateGrade(int marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }
    
    // Getter methods
    public String getRollNo() {
        return rollNo;
    }
    
    public String getSubjectCode() {
        return subjectCode;
    }
    
    public int getMarksObtained() {
        return marksObtained;
    }
    
    public String getGrade() {
        return grade;
    }
    
    // Setter methods
    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }
    
    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }
    
    public void setMarksObtained(int marksObtained) {
        this.marksObtained = marksObtained;
        this.grade = calculateGrade(marksObtained);
    }
    
    // Display result info
    public void displayResult() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Subject Code: " + subjectCode);
        System.out.println("Marks: " + marksObtained);
        System.out.println("Grade: " + grade);
    }
    
    // Convert to CSV format
    public String toCSV() {
        return rollNo + "," + subjectCode + "," + marksObtained + "," + grade;
    }
}