import java.util.Scanner;

public class FactorialUsingWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();

        // Check for positive integer
        if (number > 0) {

            int factorial = 1;
            int i = 1;

            // Compute factorial using while loop
            while (i <= number) {
                factorial = factorial * i;
                i++;
            }

            // Output
            System.out.println("The factorial of " + number + " is " + factorial);

        } else {
            System.out.println("Please enter a positive integer");
        }

        sc.close();
    }
}
