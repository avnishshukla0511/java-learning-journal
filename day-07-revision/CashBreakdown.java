import java.util.Scanner;

public class CashBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from the user
        System.out.print("Enter the Amount in Rupees: ");
        int amount = sc.nextInt();

        if (amount <= 0 || amount % 10 != 0) {
            System.out.println("Invalid amount. Please enter a positive multiple of 10.");
        } else {
            int remaining = amount;

            // Calculating denominations using a single remaining variable
            // The value of remaining is changing with every calculation
            int d500 = remaining / 500;
            remaining %= 500;

            int d200 = remaining / 200;
            remaining %= 200;

            int d100 = remaining / 100;
            remaining %= 100;

            int d50 = remaining / 50;
            remaining %= 50;

            int d20 = remaining / 20;
            remaining %= 20;

            int d10 = remaining / 10;

            int count = d500 + d200 + d100 + d50 + d20 + d10;

            // Printing each row cleanly with separate printf calls
            System.out.printf("%-25s : %d%n", "Total Number Of Notes", count);
            System.out.printf("%-25s : %d%n", "500 Rupees Notes", d500);
            System.out.printf("%-25s : %d%n", "200 Rupees Notes", d200);
            System.out.printf("%-25s : %d%n", "100 Rupees Notes", d100);
            System.out.printf("%-25s : %d%n", "50 Rupees Notes", d50);
            System.out.printf("%-25s : %d%n", "20 Rupees Notes", d20);
            System.out.printf("%-25s : %d%n", "10 Rupees Notes", d10);
        }

        sc.close();
    }
}
