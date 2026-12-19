/* Retail Discount Calculator (DiscountCalc.java): Given int orderAmount and int discountPercent, compute and print the exact discount amount and final payable amount as double without integer-division truncation. Test with (1200, 15), (999, 10), and (500, 0)
 */

import java.util.Scanner;

public class DiscountCalc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Prompt the user for order amount and discount percentage

        System.out.print("Enter the order amount: ");
        int orderAmount = sc.nextInt();

        System.out.print("Enter the discount percentage: ");
        int discountPercentage = sc.nextInt();

        // Calculate the discount amount and final amount after discount

        // orderAmount * discountPercentage multiplies as int * int before dividing by 100.0, which could overflow for very large orders
        
        double discountAmount = (orderAmount * (double) discountPercentage) / 100.0;
        double finalAmount = orderAmount - discountAmount;

        // Display the results

        System.out.println("Discount Amount: " + discountAmount);
        System.out.println("Final Amount: " + finalAmount);

        sc.close();

    }
}
