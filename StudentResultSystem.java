import java.util.*;

// Main Student Result Management System
public class StudentResultSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static Admin admin = new Admin();
    private static StudentView studentView = new StudentView();
    
    public static void main(String[] args) {
        System.out.println("=== STUDENT RESULT MANAGEMENT SYSTEM ===");
        System.out.println("Welcome to the Result Management System!");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    adminMenu();
                    break;
                case 2:
                    studentMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using the system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Admin Login");
        System.out.println("2. Student View");
        System.out.println("3. Exit");
        System.out.print("Enter your choice (1-3): ");
    }
    
    private static void adminMenu() {
        boolean adminRunning = true;
        
        while (adminRunning) {
            displayAdminMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addMarks();
                    break;
                case 3:
                    addMultipleMarksForSameStudent();
                    break;
                case 4:
                    addSubject();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    updateMarks();
                    break;
                case 7:
                    updateSubject();
                    break;
                case 8:
                    adminRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
    
    private static void displayAdminMenu() {
        System.out.println("\n=== ADMIN MENU ===");
        System.out.println("1. Add Student");
        System.out.println("2. Add Marks to Student");
        System.out.println("3. Add Multiple Marks for Same Student");
        System.out.println("4. Add Subject");
        System.out.println("5. Update Student");
        System.out.println("6. Update Marks");
        System.out.println("7. Update Subject");
        System.out.println("8. Back to Main Menu");
        System.out.print("Enter your choice (1-8): ");
    }
    
    private static void studentMenu() {
        System.out.println("\n=== STUDENT VIEW ===");
        System.out.print("Enter your Roll Number: ");
        String rollNo = scanner.next();
        
        studentView.viewMarksByRollNo(rollNo);
    }
    
    private static void addStudent() {
        System.out.println("\n=== ADD STUDENT ===");
        
        System.out.print("Enter Roll Number: ");
        String rollNo = scanner.next();
        
        System.out.print("Enter Student Name: ");
        scanner.nextLine(); // Clear buffer
        String name = scanner.nextLine();
        
        admin.addStudent(rollNo, name);
    }
    
    private static void addMarks() {
        System.out.println("\n=== ADD MARKS ===");
        
        boolean continueAdding = true;
        
        while (continueAdding) {
            System.out.print("Enter Roll Number: ");
            String rollNo = scanner.next();
            
            System.out.print("Enter Subject Code: ");
            String subjectCode = scanner.next();
            
            System.out.print("Enter Marks Obtained: ");
            int marks = scanner.nextInt();
            
            // Validate marks
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Please enter marks between 0 and 100.");
            } else {
                admin.addMarks(rollNo, subjectCode, marks);
            }
            
            // Ask if user wants to add more marks
            System.out.print("\nDo you want to add more marks? (y/n): ");
            String choice = scanner.next();
            
            if (choice.toLowerCase().equals("n") || choice.toLowerCase().equals("no")) {
                continueAdding = false;
                System.out.println("Marks entry completed!");
            }
        }
    }
    
    private static void addMultipleMarksForSameStudent() {
        System.out.println("\n=== ADD MULTIPLE MARKS FOR SAME STUDENT ===");
        
        String rollNo;
        boolean validRollNo = false;
        
        // Keep asking for roll number until a valid one is entered
        while (!validRollNo) {
            System.out.print("Enter Roll Number: ");
            rollNo = scanner.next();
            
            if (admin.checkRollNumberExists(rollNo)) {
                validRollNo = true;
                boolean continueAdding = true;
                
                while (continueAdding) {
                    System.out.print("Enter Subject Code: ");
                    String subjectCode = scanner.next();
                    
                    System.out.print("Enter Marks Obtained: ");
                    int marks = scanner.nextInt();
                    
                    // Validate marks
                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Please enter marks between 0 and 100.");
                    } else {
                        admin.addMarks(rollNo, subjectCode, marks);
                    }
                    
                    // Ask if user wants to add more marks for this student
                    System.out.print("\nDo you want to add more marks for this student? (y/n): ");
                    String choice = scanner.next();
                    
                    if (choice.toLowerCase().equals("n") || choice.toLowerCase().equals("no")) {
                        continueAdding = false;
                        System.out.println("Marks entry completed for student " + rollNo + "!");
                    }
                }
            } else {
                System.out.println("please add student");
            }
        }
    }
    
    private static void addSubject() {
        System.out.println("\n=== ADD SUBJECT ===");
        
        System.out.print("Enter Subject Code: ");
        String subjectCode = scanner.next();
        
        System.out.print("Enter Subject Name: ");
        scanner.nextLine(); // Clear buffer
        String subjectName = scanner.nextLine();
        
        System.out.print("Enter Maximum Marks: ");
        int maxMarks = scanner.nextInt();
        
        admin.addSubject(subjectCode, subjectName, maxMarks);
    }
    
    private static void updateStudent() {
        System.out.println("\n=== UPDATE STUDENT ===");
        
        System.out.print("Enter Roll Number to update: ");
        String rollNo = scanner.next();
        
        System.out.print("Enter New Name: ");
        scanner.nextLine(); // Clear buffer
        String newName = scanner.nextLine();
        
        admin.updateStudent(rollNo, newName);
    }
    
    private static void updateMarks() {
        System.out.println("\n=== UPDATE MARKS ===");
        
        System.out.print("Enter Roll Number: ");
        String rollNo = scanner.next();
        
        System.out.print("Enter Subject Code: ");
        String subjectCode = scanner.next();
        
        System.out.print("Enter New Marks: ");
        int newMarks = scanner.nextInt();
        
        // Validate marks
        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Invalid marks! Please enter marks between 0 and 100.");
            return;
        }
        
        admin.updateMarks(rollNo, subjectCode, newMarks);
    }
    
    private static void updateSubject() {
        System.out.println("\n=== UPDATE SUBJECT ===");
        
        System.out.print("Enter Subject Code to update: ");
        String subjectCode = scanner.next();
        
        System.out.print("Enter New Subject Name: ");
        scanner.nextLine(); // Clear buffer
        String newName = scanner.nextLine();
        
        System.out.print("Enter New Maximum Marks: ");
        int newMaxMarks = scanner.nextInt();
        
        admin.updateSubject(subjectCode, newName, newMaxMarks);
    }
    
    private static int getChoice() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear the buffer
            return -1;
        }
    }
}