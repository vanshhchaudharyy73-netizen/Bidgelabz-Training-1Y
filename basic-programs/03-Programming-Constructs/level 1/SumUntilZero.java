import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Read first input
        double number = sc.nextDouble();

        // Loop until user enters 0
        while (number != 0) {
            total = total + number;
            number = sc.nextDouble();
        }

        // Display result
        System.out.println("The total is " + total);

        sc.close();
    }
}
