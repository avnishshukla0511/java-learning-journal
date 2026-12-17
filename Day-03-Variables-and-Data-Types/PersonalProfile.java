import java.util.Scanner;

public class PersonalProfile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Collecting personal profile details from the user

        System.out.print("Enter your full name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.print("Enter your CGPA: ");
        float cgpa = sc.nextFloat();

        System.out.print("Enter your Graduation year: ");
        short graduationYear = sc.nextShort();

        System.out.print("Are you learning Java? (true/false): ");
        boolean isLearningJava = sc.nextBoolean();

        // Displaying the collected personal profile details
        System.out.println("\nPersonal Profile:");
        System.out.println("Full Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Is Learning Java: " + isLearningJava);

        sc.close();     
    }
}
