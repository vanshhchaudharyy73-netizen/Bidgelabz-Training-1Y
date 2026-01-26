import java.util.Scanner;

public class MultiplesBelow100While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();

        // Check for positive integer and less than 100
        if (number > 0 && number < 100) {
            System.out.println("Multiples of " + number + " below 100 are:");

            int counter = number;

            // Loop until counter < 100
            while (counter < 100) {
                System.out.println(counter);
                counter += number; // move to next multiple
            }

        } else {
            System.out.println("Please enter a positive number less than 100");
        }

        sc.close();
    }
}
