import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step a: Input the number
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        // Handle negative numbers
        number = Math.abs(number);

        // Step b: Initialize count variable
        int count = 0;

        // Step c: Loop until number becomes 0
        if (number == 0) {
            count = 1; // Edge case: 0 has 1 digit
        } else {
            while (number != 0) {
                // Step d: Remove the last digit
                number = number / 10;

                // Step e: Increment count
                count++;
            }
        }

        // Step f: Display the count
        System.out.println("Number of digits: " + count);

        sc.close();
    }
}
