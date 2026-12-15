import java.util.Scanner;

public class EvenOddChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        long number = sc.nextLong();
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
        System.out.println("Thank you for using the Even-Odd Checker!");
        sc.close();
    }
}

// Complexity target: \(O(1)\) time and \(O(1)\) extra space.