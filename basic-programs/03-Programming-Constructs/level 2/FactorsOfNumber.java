import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();

        // Check for positive integer
        if (number > 0) {
            System.out.println("Factors of " + number + " are:");

            // Loop to find factors
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }

        } else {
            System.out.println("Please enter a positive integer");
        }

        sc.close();
    }
}
