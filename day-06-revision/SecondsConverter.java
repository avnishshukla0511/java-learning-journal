import java.util.Scanner;

public class SecondsConverter {

    public static void main(String[] args) {
        System.out.print("Enter the value of Seconds to converts in the format (h : m : s): ");

        Scanner sc = new Scanner(System.in);
        int totalSeconds = sc.nextInt();

        int hours = totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        System.out.println(totalSeconds + " seconds = " + hours + "h : " + minutes + "m : " + seconds + "s");

        sc.close();
    }
}
