import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();

        // Check if natural number
        if (number > 0) {

            // Loop from 1 to number
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is even number");
                } else {
                    System.out.println(i + " is odd number");
                }
            }

        } else {
            System.out.println("Please enter a natural number");
        }

        sc.close();
    }
}
