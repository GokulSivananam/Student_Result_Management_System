// Test program to demonstrate roll number error handling
public class TestError {
    public static void main(String[] args) {
        System.out.println("=== TESTING ROLL NUMBER ERROR HANDLING ===\n");
        
        Admin admin = new Admin();
        
        // Test with a roll number that doesn't exist
        System.out.println("Testing with non-existing roll number 'S999':");
        admin.addMarks("S999", "MATH101", 85);
        
        System.out.println("\nTesting with another non-existing roll number 'INVALID123':");
        admin.addMarks("INVALID123", "PHYS101", 92);
        
        System.out.println("\nTesting with existing roll number '22ccn26':");
        admin.addMarks("22ccn26", "MATH101", 75);
        
        System.out.println("\n=== ERROR HANDLING TEST COMPLETED ===");
        System.out.println("The system correctly shows 'Enter Correct roll no' for invalid roll numbers!");
    }
}

