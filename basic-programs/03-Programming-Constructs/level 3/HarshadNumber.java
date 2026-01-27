import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step b: Input the number
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        // Store original number for final check
        int originalNumber = number;

        // Step c: Initialize sum variable
        int sum = 0;

        // Handle negative numbers
        number = Math.abs(number);

        // Step d: Loop to access each digit
        while (number != 0) {
            int digit = number % 10; // Get last digit
            sum += digit;            // Step e: Add digit to sum
            number = number / 10;    // Remove last digit
        }

        // Step f & g: Check divisibility
        if (originalNumber % sum == 0) {
            System.out.println(originalNumber + " is a Harshad Number");
        } else {
            System.out.println(originalNumber + " is not a Harshad Number");
        }

        sc.close();
    }
}
