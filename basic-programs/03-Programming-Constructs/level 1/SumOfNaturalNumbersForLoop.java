import java.util.Scanner;

public class SumOfNaturalNumbersForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int n = sc.nextInt();

        // Check natural number
        if (n > 0) {

            // Using formula
            int formulaSum = n * (n + 1) / 2;

            // Using for loop
            int loopSum = 0;
            for (int i = 1; i <= n; i++) {
                loopSum = loopSum + i;
            }

            // Display results
            System.out.println("Sum using formula is " + formulaSum);
            System.out.println("Sum using for loop is " + loopSum);

            // Compare results
            if (formulaSum == loopSum) {
                System.out.println("Both computations are correct.");
            } else {
                System.out.println("The computations are not matching.");
            }

        } else {
            System.out.println("The number " + n + " is not a natural number");
        }

        sc.close();
    }
}
