import java.util.*;
import java.io.*;

// Admin class - handles all admin operations
public class Admin {
    private static final String STUDENTS_FILE = "students.csv";
    private static final String SUBJECTS_FILE = "subjects.csv";
    private static final String RESULTS_FILE = "results.csv";
    
    // Add new student
    public void addStudent(String rollNo, String name) {
        try (FileWriter fw = new FileWriter(STUDENTS_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Check if file is empty to add header
            File file = new File(STUDENTS_FILE);
            if (file.length() == 0) {
                pw.println("RollNo,Name");
            }
            
            pw.println(rollNo + "," + name);
            System.out.println("Student added successfully!");
            
        } catch (IOException e) {
            System.err.println("Error adding student: " + e.getMessage());
        }
    }
    
    // Add new subject
    public void addSubject(String subjectCode, String subjectName, int maxMarks) {
        try (FileWriter fw = new FileWriter(SUBJECTS_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Check if file is empty to add header
            File file = new File(SUBJECTS_FILE);
            if (file.length() == 0) {
                pw.println("SubjectCode,SubjectName,MaxMarks");
            }
            
            pw.println(subjectCode + "," + subjectName + "," + maxMarks);
            System.out.println("Subject added successfully!");
            
        } catch (IOException e) {
            System.err.println("Error adding subject: " + e.getMessage());
        }
    }
    
    // Check if roll number exists
    public boolean checkRollNumberExists(String rollNo) {
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 1 && parts[0].equals(rollNo)) {
                    return true;
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error checking roll number: " + e.getMessage());
        }
        
        return false;
    }
    
    // Add marks for student
    public void addMarks(String rollNo, String subjectCode, int marks) {
        // Check if roll number exists
        if (!checkRollNumberExists(rollNo)) {
            System.out.println("please add student");
            return;
        }
        
        // Validate marks
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Please enter marks between 0 and 100.");
            return;
        }
        
        try (FileWriter fw = new FileWriter(RESULTS_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            
            // Check if file is empty to add header
            File file = new File(RESULTS_FILE);
            if (file.length() == 0) {
                pw.println("RollNo,SubjectCode,Marks,Grade");
            }
            
            String grade = calculateGrade(marks);
            pw.println(rollNo + "," + subjectCode + "," + marks + "," + grade);
            System.out.println("Marks added successfully!");
            
        } catch (IOException e) {
            System.err.println("Error adding marks: " + e.getMessage());
        }
    }
    
    // Update student information
    public void updateStudent(String rollNo, String newName) {
        List<Student> students = loadStudents();
        boolean found = false;
        
        for (Student student : students) {
            if (student.getRollNo().equals(rollNo)) {
                student.setName(newName);
                found = true;
                break;
            }
        }
        
        if (found) {
            saveStudents(students);
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
    
    // Update marks
    public void updateMarks(String rollNo, String subjectCode, int newMarks) {
        // Check if roll number exists
        if (!checkRollNumberExists(rollNo)) {
            System.out.println("please add student");
            return;
        }
        
        List<Result> results = loadResults();
        boolean found = false;
        
        for (Result result : results) {
            if (result.getRollNo().equals(rollNo) && result.getSubjectCode().equals(subjectCode)) {
                result.setMarksObtained(newMarks);
                found = true;
                break;
            }
        }
        
        if (found) {
            saveResults(results);
            System.out.println("Marks updated successfully!");
        } else {
            System.out.println("Result not found!");
        }
    }
    
    // Update subject
    public void updateSubject(String subjectCode, String newName, int newMaxMarks) {
        List<Subject> subjects = loadSubjects();
        boolean found = false;
        
        for (Subject subject : subjects) {
            if (subject.getSubjectCode().equals(subjectCode)) {
                subject.setSubjectName(newName);
                subject.setMaxMarks(newMaxMarks);
                found = true;
                break;
            }
        }
        
        if (found) {
            saveSubjects(subjects);
            System.out.println("Subject updated successfully!");
        } else {
            System.out.println("Subject not found!");
        }
    }
    
    // Calculate grade
    private String calculateGrade(int marks) {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B+";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }
    
    // Load students from CSV
    private List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    students.add(new Student(parts[0], parts[1]));
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading students: " + e.getMessage());
        }
        
        return students;
    }
    
    // Load subjects from CSV
    private List<Subject> loadSubjects() {
        List<Subject> subjects = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(SUBJECTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    subjects.add(new Subject(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading subjects: " + e.getMessage());
        }
        
        return subjects;
    }
    
    // Load results from CSV
    private List<Result> loadResults() {
        List<Result> results = new ArrayList<>();
        
        try (BufferedReader br = new BufferedReader(new FileReader(RESULTS_FILE))) {
            String line;
            boolean isFirstLine = true;
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }
                
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    results.add(new Result(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error loading results: " + e.getMessage());
        }
        
        return results;
    }
    
    // Save students to CSV
    private void saveStudents(List<Student> students) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            pw.println("RollNo,Name");
            for (Student student : students) {
                pw.println(student.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Error saving students: " + e.getMessage());
        }
    }
    
    // Save subjects to CSV
    private void saveSubjects(List<Subject> subjects) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(SUBJECTS_FILE))) {
            pw.println("SubjectCode,SubjectName,MaxMarks");
            for (Subject subject : subjects) {
                pw.println(subject.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Error saving subjects: " + e.getMessage());
        }
    }
    
    // Save results to CSV
    private void saveResults(List<Result> results) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(RESULTS_FILE))) {
            pw.println("RollNo,SubjectCode,Marks,Grade");
            for (Result result : results) {
                pw.println(result.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Error saving results: " + e.getMessage());
        }
    }
}
