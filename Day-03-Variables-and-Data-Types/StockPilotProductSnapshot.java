import java.util.Scanner;

public class StockPilotProductSnapshot {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
    
       // Collecting product details from the user

       System.out.print("Enter the product name: "); 
       String productName = sc.nextLine();

       System.out.print("Enter the SKU: ");
       String sku = sc.nextLine();

       System.out.print("Enter the category initial: ");
       char categoryInitial = sc.next().charAt(0);

       System.out.print("Enter the quantity: ");
       int quantity = sc.nextInt();

       System.out.print("Enter the price: ");
       double price = sc.nextDouble();

       System.out.print("Enter the availability status (true/false): ");
       boolean isAvailable = sc.nextBoolean();

       System.out.print("Enter the product rating (1-5): ");
       float productRating = sc.nextFloat();

       System.out.print("Enter the warehouse code: ");
       short warehouseCode = sc.nextShort();

       sc.close();

       // Displaying the collected product details as Inventory Snapshot

         System.out.println("\nInventory Snapshot:");
         System.out.println("Product Name: " + productName);
         System.out.println("SKU: " + sku);
         System.out.println("Category Initial: " + categoryInitial);
         System.out.println("Quantity: " + quantity);
         System.out.println("Price: ₹" + price);
         System.out.println("Is Available: " + isAvailable);
         System.out.println("Product Rating: " + productRating);
         System.out.println("Warehouse Code: " + warehouseCode);

        // Additional logic can be added here to process the collected data further, such as saving it to a database or performing calculations.

        System.out.println("\nThank you for providing the product details!");
    }
}
