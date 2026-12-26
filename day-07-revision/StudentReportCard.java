import java.util.Scanner;

public class StudentReportCard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from the user :
        System.out.print("Enter student's roll number: ");
        int rollNumber = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter student's name: ");
        String studentName = sc.nextLine();

        System.out.print("Marks in Mathematics out of 100: ");
        int mathematics = sc.nextInt();

        System.out.print("Marks in Science out of 100: ");
        int science = sc.nextInt();

        System.out.print("Marks in English out of 100: ");
        int english = sc.nextInt();

        sc.close();

        // Performing calculations :
        int totalMarks = mathematics + science + english;
        double percentage = (totalMarks/300.0)*100;
        System.out.printf("%-25s : %s%n", "Student's Name", studentName.trim().toUpperCase());
        System.out.printf("%-25s : %d%n","Student's Roll Number", rollNumber);
        System.out.printf("%-25s : %d%n", "Total Marks Out Of 300", totalMarks);
        System.out.printf("%-25s : %.2f%%%n", "Percentage Obtained", percentage);

        char grade;
        if(percentage>=90){
            grade = 'A';
        }else if(percentage>=75){
            grade = 'B';
        }else if(percentage>=60){
            grade = 'C';
        }else if(percentage>=40){
            grade = 'D';
        }else {
            grade = 'F';
        }

        System.out.printf("%-25s : %c%n", "Grade obtained", grade);
    }
}
