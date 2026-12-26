import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class BillCalculator {
    public static void main(String[] args) {

        // Taking input from the user :

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the quantity: ");
        int quantity = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter the name of the product: ");
        String productName = sc.nextLine();

        System.out.print("Enter the price per unit: ");
        BigDecimal unitPrice = sc.nextBigDecimal();

        System.out.print("Enter the Discount percentage: ");
        BigDecimal discountPercent = sc.nextBigDecimal();

        sc.close();

        // Performing the calculations :

        // The trap not to get in : In Java, you cannot use the * operator with BigDecimal objects because Java does not support operator overloading for custom classes—you must use the .multiply() method instead.

        BigDecimal subTotal = unitPrice.multiply(BigDecimal.valueOf(quantity)).setScale(2, RoundingMode.HALF_UP);

        // Multiply first, divide second: Multiplying before dividing preserves extra decimal places during intermediate steps and avoids needing new BigDecimal("100") (you can use BigDecimal.valueOf(100)):

        BigDecimal discount = subTotal
                .multiply(discountPercent)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        BigDecimal taxableAmount = subTotal.subtract(discount);

        BigDecimal gst = taxableAmount.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);

        BigDecimal total = taxableAmount.add(gst);

        // We can also add different print lines for different calculated values
        
        System.out.printf("%-18s : %s%n", "Product Name", productName);
        System.out.printf("%-18s : %.2f%n", "Bill Sub Total", subTotal);
        System.out.printf("%-18s : %.2f%n", "Discount Given", discount);
        System.out.printf("%-18s : %.2f%n", "Taxable Amount", taxableAmount);
        System.out.printf("%-18s : %.2f%n", "GST Amount", gst);
        System.out.printf("Final Value of %s is %.2f%n", productName, total);

    }
}
