// Test Demo for Student Result Management System
public class TestDemo {
    public static void main(String[] args) {
        System.out.println("=== STUDENT RESULT MANAGEMENT SYSTEM DEMO ===\n");
        
        Admin admin = new Admin();
        StudentView studentView = new StudentView();
        
        // Step 1: Add Students
        System.out.println("1. Adding Students...");
        admin.addStudent("S001", "John Smith");
        admin.addStudent("S002", "Sarah Johnson");
        admin.addStudent("S003", "Mike Wilson");
        
        // Step 2: Add Subjects
        System.out.println("\n2. Adding Subjects...");
        admin.addSubject("MATH101", "Mathematics", 100);
        admin.addSubject("PHYS101", "Physics", 100);
        admin.addSubject("ENG101", "English", 100);
        
        // Step 3: Add Marks
        System.out.println("\n3. Adding Marks...");
        admin.addMarks("S001", "MATH101", 85);
        admin.addMarks("S001", "PHYS101", 92);
        admin.addMarks("S001", "ENG101", 78);
        
        admin.addMarks("S002", "MATH101", 90);
        admin.addMarks("S002", "PHYS101", 88);
        admin.addMarks("S002", "ENG101", 95);
        
        admin.addMarks("S003", "MATH101", 75);
        admin.addMarks("S003", "PHYS101", 82);
        admin.addMarks("S003", "ENG101", 88);
        
        // Step 4: View Student Results
        System.out.println("\n4. Viewing Student Results...");
        studentView.viewMarksByRollNo("S001");
        studentView.viewMarksByRollNo("S002");
        studentView.viewMarksByRollNo("S003");
        
        // Step 5: Update Student
        System.out.println("\n5. Updating Student...");
        admin.updateStudent("S001", "John Smith Jr.");
        
        // Step 6: Update Marks
        System.out.println("\n6. Updating Marks...");
        admin.updateMarks("S001", "MATH101", 90);
        
        // Step 7: Update Subject
        System.out.println("\n7. Updating Subject...");
        admin.updateSubject("MATH101", "Advanced Mathematics", 100);
        
        // Step 8: View Updated Results
        System.out.println("\n8. Viewing Updated Results...");
        studentView.viewMarksByRollNo("S001");
        
        System.out.println("\n=== DEMO COMPLETED ===");
        System.out.println("CSV files created: students.csv, subjects.csv, results.csv");
        System.out.println("System is ready to use!");
    }
}

