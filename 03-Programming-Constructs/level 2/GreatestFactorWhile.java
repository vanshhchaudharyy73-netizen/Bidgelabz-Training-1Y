import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();

        // Initialize greatestFactor
        int greatestFactor = 1;

        // Initialize counter
        int counter = number - 1;

        // While loop from number-1 down to 1
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break; // Exit loop when greatest factor is found
            }
            counter--;
        }

        // Display result
        System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);

        sc.close();
    }
}
