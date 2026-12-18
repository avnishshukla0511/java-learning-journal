import java.util.Scanner;

public class StudentPerformanceRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Collecting student performance information
        System.out.print("Enter the student's name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter the roll number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter Mathematics marks: ");
        float mathematicsMarks = sc.nextFloat();

        System.out.print("Enter Java Core marks: ");
        float javaCoreMarks = sc.nextFloat();

        System.out.print("Enter AI marks: ");
        float aiMarks = sc.nextFloat();

        System.out.print("Enter CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.print("Has the student passed? (true/false): ");
        boolean hasPassed = sc.nextBoolean();

        sc.close();

        // Displaying the collected student record
        System.out.println("\nStudent Performance Record:");
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Mathematics Marks: " + mathematicsMarks);
        System.out.println("Java Core Marks: " + javaCoreMarks);
        System.out.println("AI Marks: " + aiMarks);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Has Passed: " + hasPassed);
    }
}
