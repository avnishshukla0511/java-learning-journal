import java.util.Scanner;

public class UnitConverter {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Getting the input from the user that which type of Conversion they want to
            // perform :

            System.out.printf(
                    "|Press 1 : For kilometers (km) to Miles (mi) Conversion| %n|Press 2 : For Kilograms (kg) to Pounds (lb) Conversion| %n|Press 3 : For Celsius (°C) to Fahrenheit (°F) Conversion| %n|Press 4 : For Liters (L) to Gallons (gal, US) Conversion| %n");

            System.out.println();

            System.out.print("User Please Enter Your Choice From The Above: ");

            int choice = 0; // 1. Declared outside the loop so you can use it later

            boolean valid = false;

            while (!valid) {
                if (sc.hasNextInt()) {
                    choice = sc.nextInt(); // 2. Assign the value (no 'int' keyword here)
                    sc.nextLine(); // Clear the leftover Enter key

                    if (choice>=1 && choice<=4) {
                        valid = true; // Only exit the loop if it's a valid
                    } else {
                        System.out.printf("Invalid Input '%d'. Enter A Valid Choice: ", choice);
                    }

                } else {
                    String badInput = sc.nextLine(); // 3. Clears the invalid input
                    System.out.printf("Invalid Input '%s'. Please Enter A Valid Choice From the Above Choices: ",
                            badInput);
                }
            }

            // Going with operations that need to be performed on the basis of choice :

            // For Kilometers (km) to Miles (mi) Conversion
            if (choice == 1) {

                System.out.print("Enter The Distance in Kilometers (km): ");

                double km = 0;
                valid = false;

                while (!valid) {
                    if (sc.hasNextDouble()) {
                        km = sc.nextDouble(); 
                        sc.nextLine(); // Clear the leftover Enter key

                        if (km >= 0) {
                            valid = true;
                        } else {
                            System.out.printf("Distance Cannot Be Negative '%.2f'. Enter A Valid Distance: ", km);
                        }

                    } else {
                        String badInput = sc.nextLine(); // Now safely reads the full invalid line
                        System.out.printf("Invalid Input '%s'. Please Enter A Valid Distance: ", badInput);
                    }
                }

                double miles = km * 0.621371;
                System.out.printf("%.2f kilometers (km) = %.2f Miles (mi)%n", km, miles);
            }

            //For Kilograms (kg) to Pounds (lb) Conversion
            if (choice == 2) {

                System.out.print("Enter The Weight in Kilograms (kg): ");

                double kg = 0;
                valid = false;

                while (!valid) {
                    if (sc.hasNextDouble()) {
                        kg = sc.nextDouble();
                        sc.nextLine(); // Clear the leftover Enter key

                        if (kg >= 0) {
                            valid = true; // Only exit the loop if it's a valid, non-negative number
                        } else {
                            System.out.printf("Weight Cannot Be Negative '%.2f'. Enter A Valid Weight: ", kg);
                        }

                    } else {
                        String badInput = sc.nextLine(); // Now safely reads the full invalid line
                        System.out.printf("Invalid Input '%s'. Please Enter A Valid Weight: ", badInput);
                    }
                }

                double pounds = kg * 2.20462;
                System.out.printf("%.2f Kilograms (kg) = %.2f Pounds (lb)%n", kg, pounds);
            }

            //For Celsius (°C) to Fahrenheit (°F) Conversion
            if (choice == 3) {

                System.out.print("Enter The Temperature In Celsius: ");

                double celsiusTemperature = 0;
                valid = false;

                while (!valid) {
                    if (sc.hasNextDouble()) {
                        celsiusTemperature = sc.nextDouble(); 
                        sc.nextLine(); // Clear the leftover Enter key

                        if (celsiusTemperature >= -273.15) {
                            valid = true;
                        } else {
                            System.out.printf("Temperature Cannot Go Below Absolute Zero '%.2f'. Enter A Valid Temperature In Celsius: ", celsiusTemperature);
                        }

                    } else {
                        String badInput = sc.nextLine(); // Now safely reads the full invalid line
                        System.out.printf("Invalid Input '%s'. Please Enter A Valid Temperature In Celsius: ", badInput);
                    }
                }

                double fahrenheitTemperature = (celsiusTemperature * 9.0 / 5.0) + 32.0; // we are widening the range else it would have been treated as int calculation
                System.out.printf("%.2f Celsius°C = %.2f Fahrenheit°F%n", celsiusTemperature, fahrenheitTemperature);
            }


            //For Liters (L) to Gallons (gal, US) Conversion
            if (choice == 4) {

                System.out.print("Enter The Volume in Liters (L): ");

                double liters = 0;
                valid = false;

                while (!valid) {
                    if (sc.hasNextDouble()) {
                        liters = sc.nextDouble(); 
                        sc.nextLine(); // Clear the leftover Enter key

                        if (liters >= 0) {
                            valid = true; // Only exit the loop if it's a valid, non-negative number
                        } else {
                            System.out.printf("Volume Cannot Be Negative '%.2f'. Enter A Valid Volume: ", liters);
                        }

                    } else {
                        String badInput = sc.nextLine(); // Now safely reads the full invalid line
                        System.out.printf("Invalid Input '%s'. Please Enter A Valid Volume: ", badInput);
                    }
                }

                double gallons = liters * 0.264172;
                System.out.printf("%.2f Liters (L) = %.2f Gallons (gal, US)%n", liters, gallons);
            }
        }
    }
}
