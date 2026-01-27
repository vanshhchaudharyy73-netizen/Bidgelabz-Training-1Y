import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int year = sc.nextInt();

        // Check for valid year (Gregorian calendar starts from 1582)
        if (year >= 1582) {

            // Approach 1: Multiple if-else statements
            if (year % 4 == 0) {
                if (year % 100 == 0) {
                    if (year % 400 == 0) {
                        System.out.println(year + " is a Leap Year (Approach 1)");
                    } else {
                        System.out.println(year + " is not a Leap Year (Approach 1)");
                    }
                } else {
                    System.out.println(year + " is a Leap Year (Approach 1)");
                }
            } else {
                System.out.println(year + " is not a Leap Year (Approach 1)");
            }

            // Approach 2: Single if with logical operators
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " is a Leap Year (Approach 2)");
            } else {
                System.out.println(year + " is not a Leap Year (Approach 2)");
            }

        } else {
            System.out.println("Year must be 1582 or later.");
        }

        sc.close();
    }
}
