import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.println("The temperature in Fahrenheit is: " + fahrenheit + "\u00B0F");
        sc.close();
    }
}

// Complexity: Once you have the input, this conversion takes constant time, \(O(1)\), and constant extra space, \(O(1)\).