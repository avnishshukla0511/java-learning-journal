/* Cash Register Variance & Guarded Unit Price (RegisterCheck.java):
Given double expectedCash, double countedCash, int totalItemsSold, and int damagedItems: 
Compute variance = countedCash - expectedCash.

Compute netItems = totalItemsSold - damagedItems.

Using a short-circuit guard (no if block needed for the boolean check, or an if using &&), safely evaluate whether averageRevenuePerNetItem (countedCash / netItems) exceeds 150.0 without crashing when netItems <= 0.

Edge cases to test: (1500.0, 1500.0, 10, 0), (0.0, 0.0, 5, 5), (1000.0, 950.5, 4, 1).

Complexity: O(1) time, O(1) space.
*/

import java.util.Scanner;

public class RegisterCheck {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // Read inputs
        System.out.print("Enter expected cash: ");
        double expectedCash = sc.nextDouble();
        System.out.print("Enter counted cash: ");
        double countedCash = sc.nextDouble();
        System.out.print("Enter total items sold: ");
        int totalItemsSold = sc.nextInt();
        System.out.print("Enter damaged items: ");
        int damagedItems = sc.nextInt();

        // Compute variance
        double variance = countedCash - expectedCash;

        // Compute net items
        int netItems = totalItemsSold - damagedItems;

        // Safely compute average revenue per net item
        double averageRevenuePerNetItem = netItems > 0 ? (countedCash / netItems) : 0.0;

        // Check if average revenue exceeds 150.0
        boolean exceedsThreshold = (netItems > 0) && (averageRevenuePerNetItem > 150.0);

        // Output results
        System.out.printf("Variance: %.2f%n", variance);
        System.out.printf("Average Revenue per Net Item: %.2f%n", averageRevenuePerNetItem);
        System.out.println("Exceeds Threshold: " + exceedsThreshold);

        sc.close();
    }
}
