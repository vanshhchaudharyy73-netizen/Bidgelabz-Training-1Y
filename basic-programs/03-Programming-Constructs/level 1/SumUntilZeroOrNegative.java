import java.util.Scanner;

public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Infinite loop
        while (true) {
            double number = sc.nextDouble();

            // Break condition
            if (number <= 0) {
                break;
            }

            // Add to total
            total = total + number;
        }

        // Display result
        System.out.println("The total is " + total);

        sc.close();
    }
}
