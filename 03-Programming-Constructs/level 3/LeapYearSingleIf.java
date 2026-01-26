import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int year = sc.nextInt();

        // Check for valid Gregorian calendar year
        if (year >= 1582) {

            // Single if condition using && and ||
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }

        } else {
            System.out.println("Year must be 1582 or later.");
        }

        sc.close();
    }
}
