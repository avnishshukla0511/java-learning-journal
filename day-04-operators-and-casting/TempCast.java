/* Temperature Truncation vs. Rounding Check (TempCast.java): Given a double celsius, print the Fahrenheit value as a double, the truncated int value via (int) cast, and the result of casting celsius to int before converting—so you can see the precision loss. Test with 36.6, -10.8, and 0.0. 
*/

import java.util.Scanner;

public class TempCast {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Prompt the user for Celsius temperature

        System.out.print("Enter the Celsius temperature: ");
        double celsius = sc.nextDouble();

        // Convert Celsius to Fahrenheit

        double fahrenheit = (celsius * 9 / 5) + 32;

        // Truncate the Fahrenheit value to int

        int truncatedFahrenheit = (int) fahrenheit;

        // Cast Celsius to int before converting to Fahrenheit

        int celsiusAsInt = (int) celsius;
        double fahrenheitFromIntCelsius = (celsiusAsInt * 9.0 / 5) + 32;

        // Display the results

        System.out.println("Fahrenheit (double): " + fahrenheit);
        System.out.println("Truncated Fahrenheit (int): " + truncatedFahrenheit);
        System.out.println("Fahrenheit from int Celsius: " + fahrenheitFromIntCelsius);

        sc.close();

    }
}
