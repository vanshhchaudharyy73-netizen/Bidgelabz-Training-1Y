import java.util.Scanner;

public class PowerOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();
        int power = sc.nextInt();

        // Check for positive integers
        if (number >= 0 && power >= 0) {

            int result = 1;

            // Compute power using for loop
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            // Display result
            System.out.println(number + " raised to the power " + power + " is " + result);

        } else {
            System.out.println("Please enter positive integers for number and power");
        }

        sc.close();
    }
}
