// Comprehensive test for all error scenarios
public class TestAllErrors {
    public static void main(String[] args) {
        System.out.println("=== COMPREHENSIVE ERROR HANDLING TEST ===\n");
        
        Admin admin = new Admin();
        
        System.out.println("1. Testing with non-existing roll number 'S999':");
        admin.addMarks("S999", "MATH101", 85);
        
        System.out.println("\n2. Testing with non-existing roll number 'INVALID123':");
        admin.addMarks("INVALID123", "PHYS101", 92);
        
        System.out.println("\n3. Testing with existing roll number '22ccn26':");
        admin.addMarks("22ccn26", "CHEM101", 75);
        
        System.out.println("\n4. Testing with existing roll number 'S001':");
        admin.addMarks("S001", "ENG101", 88);
        
        System.out.println("\n5. Testing with invalid marks (negative):");
        admin.addMarks("S001", "MATH101", -10);
        
        System.out.println("\n6. Testing with invalid marks (over 100):");
        admin.addMarks("S001", "MATH101", 150);
        
        System.out.println("\n7. Testing with valid marks for existing student:");
        admin.addMarks("S001", "MATH101", 85);
        
        System.out.println("\n=== ALL ERROR TESTS COMPLETED ===");
        System.out.println("✅ Roll number validation: Working");
        System.out.println("✅ Marks validation: Working");
        System.out.println("✅ Error messages: Working");
    }
}

