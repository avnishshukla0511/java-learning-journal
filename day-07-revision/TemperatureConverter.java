import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the temperature: ");
        double temperature = Double.parseDouble(sc.nextLine().trim());

        System.out.print("Enter the unit (C or F): ");
        String unit = sc.nextLine().trim();

        sc.close();

        // Determining Calculations
        if (unit.equalsIgnoreCase("c")) {
            double fahrenheit = (temperature * (9.0 / 5.0)) + 32;
            double kelvin = temperature + 273.15;
            System.out.printf("%-30s : %.2f\u00B0C%n", "Temperature in Celsius", temperature);
            System.out.printf("%-30s : %.2f\u00B0F%n", "Temperature in Fahrenheit", fahrenheit);
            System.out.printf("%-30s : %.2f K%n", "Temperature in Kelvin", kelvin);
        } else if (unit.equalsIgnoreCase("f")) {
            double celsius = (temperature - 32) * 5.0 / 9.0;
            double kelvin = celsius + 273.15;
            System.out.printf("%-30s : %.2f\u00B0C%n", "Temperature in Celsius", celsius);
            System.out.printf("%-30s : %.2f\u00B0F%n", "Temperature in Fahrenheit", temperature);
            System.out.printf("%-30s : %.2f K%n", "Temperature in Kelvin", kelvin);
        } else {
            System.out.println("Invalid unit. Please enter C or F.");
        }

    }
}
