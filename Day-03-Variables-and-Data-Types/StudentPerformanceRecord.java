import java.util.Scanner;

public class StudentPerformanceRecord {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Collecting student performance details from the user

        System.out.print("Enter student's name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter student's roll number: ");
        int rollNumber = sc.nextInt();

        System.out.print("Enter student's marks in Mathematics: ");
        float mathMarks = sc.nextFloat();

        System.out.print("Enter student's marks in Java Core: ");
        float javaMarks = sc.nextFloat();

        System.out.print("Enter student's marks in AI: ");
        float aiMarks = sc.nextFloat();

        System.out.print("Enter student's CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.print("Whether the student has passed or failed (true/false): ");
        boolean hasPassed = sc.nextBoolean();

        sc.close();

        // Displaying the collected student performance details

        System.out.println("\nStudent Performance Record:");
        System.out.println("Name: " + studentName);
        System.out.println("Roll Number: A" + rollNumber);
        System.out.println("Mathematics Marks: " + mathMarks);
        System.out.println("Java Core Marks: " + javaMarks);
        System.out.println("AI Marks: " + aiMarks);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Has Passed: " + hasPassed);

    }
}
