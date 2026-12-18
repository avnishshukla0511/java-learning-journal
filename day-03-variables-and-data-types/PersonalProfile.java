import java.util.Scanner;

public class PersonalProfile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Collecting personal profile information
        System.out.print("Enter your full name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.print("Enter your graduation year: ");
        short graduationYear = sc.nextShort();

        System.out.print("Are you learning Java? (true/false): ");
        boolean isLearningJava = sc.nextBoolean();

        sc.close();

        // Displaying the collected profile information
        System.out.println("\nPersonal Profile:");
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Learning Java: " + isLearningJava);
    }
}
