import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Taking input from the user :
        System.out.print("Enter the principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter the rate of interest: ");
        double rate = sc.nextDouble();

        System.out.print("Enter the time period: ");
        double time = sc.nextDouble();

        sc.close();

        // Performing the calculations:
        System.out.printf("%-20s : %.2f%n", "Principal", principal);
        // For calculating simple interest:
        double simpleInterest = (principal*rate*time)/100;
        System.out.printf("%-20s : %.2f%n", "Simple Interest", simpleInterest);
        double siAmount = principal + simpleInterest;
        System.out.printf("%-20s : %.2f%n", "Amount on SI", siAmount);

        // For calculating compound interest :
        double ciAmount = principal*(Math.pow((1 + (rate/100)), time));
        double compoundInterest = ciAmount - principal;
        System.out.printf("%-20s : %.2f%n", "Compound Interest", compoundInterest);
        System.out.printf("%-20s : %.2f%n", "Amount On CI", ciAmount);

        // Final print statement :
        System.out.printf("SI calculated : %.2f | CI calculated : %.2f%n", simpleInterest, compoundInterest);

    }
}
