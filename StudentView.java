import java.util.*;
import java.io.*;

// StudentView class - allows students to view their marks
public class StudentView {
    private static final String RESULTS_FILE = "results.csv";
    private static final String STUDENTS_FILE = "students.csv";
    
    // View marks by roll number
    public void viewMarksByRollNo(String rollNo) {
        List<Result> studentResults = getResultsForStudent(rollNo);
        
        if (studentResults.isEmpty()) {
            System.out.println("No results found for Roll No: " + rollNo);
            return;
        }
        
        // Get student name
        String studentName = getStudentName(rollNo);
        
        System.out.println("\n=== STUDENT RESULT ===");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + studentName);
        System.out.println("----------------------------------------");
        System.out.printf("%-15s %-10s %-8s%n", "Subject Code", "Marks", "Grade");
        System.out.println("----------------------------------------");
        
        int totalMarks = 0;
        int subjectCount = 0;
        
        for (Result result : studentResults) {
            System.out.printf("%-15s %-10d %-8s%n", 
                result.getSubjectCode(), 
                result.getMarksObtained(), 
                result.getGrade());
            totalMarks += result.getMarksObtained();
            subjectCount++;
        }
        
        System.out.println("----------------------------------------");
        System.out.println("Total Marks: " + totalMarks);
        if (subjectCount > 0) {
            double percentage = (double) totalMarks / (subjectCount * 100) * 100;
            System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
            System.out.println("Overall Grade: " + calculateOverallGrade(totalMarks, subjectCount));
        }
        System.out.println("========================================\n");
    }
    
    // Get results for specific student
    private List<Result> getResultsForStudent(String rollNo) {
        List<Result> studentResults = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(RESULTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 4 && parts[0].equals(rollNo)) {
                    studentResults.add(new Result(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading results: " + e.getMessage());
        }
        
        return studentResults;
    }
    
    // Get student name by roll number
    private String getStudentName(String rollNo) {
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 2 && parts[0].equals(rollNo)) {
                    return parts[1];
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading student: " + e.getMessage());
        }
        
        return "Unknown";
    }
    
    // Calculate overall grade
    private String calculateOverallGrade(int totalMarks, int subjectCount) {
        if (subjectCount == 0) return "N/A";
        
        double average = (double) totalMarks / subjectCount;
        
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B+";
        else if (average >= 60) return "B";
        else if (average >= 50) return "C";
        else if (average >= 40) return "D";
        else return "F";
    }
}

