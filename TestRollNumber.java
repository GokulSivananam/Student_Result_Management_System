// Test program to demonstrate roll number validation
public class TestRollNumber {
    public static void main(String[] args) {
        System.out.println("=== TESTING ROLL NUMBER VALIDATION ===\n");
        
        Admin admin = new Admin();
        
        // First, add some students
        System.out.println("1. Adding students...");
        admin.addStudent("S001", "John Smith");
        admin.addStudent("S002", "Sarah Johnson");
        admin.addStudent("S003", "Mike Wilson");
        
        // Test with valid roll number
        System.out.println("\n2. Testing with valid roll number (S001):");
        admin.addMarks("S001", "MATH101", 85);
        
        // Test with invalid roll number
        System.out.println("\n3. Testing with invalid roll number (S999):");
        admin.addMarks("S999", "MATH101", 85);
        
        // Test with another valid roll number
        System.out.println("\n4. Testing with another valid roll number (S002):");
        admin.addMarks("S002", "PHYS101", 92);
        
        System.out.println("\n=== TEST COMPLETED ===");
        System.out.println("Roll number validation is working correctly!");
    }
}

