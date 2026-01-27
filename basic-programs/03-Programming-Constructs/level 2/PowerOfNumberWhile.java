import java.util.Scanner;

public class PowerOfNumberWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        int number = sc.nextInt();
        int power = sc.nextInt();

        // Check for non-negative integers
        if (number >= 0 && power >= 0) {

            int result = 1;
            int counter = 0;

            // While loop until counter equals power
            while (counter < power) {
                result = result * number;
                counter++;
            }

            // Display result
            System.out.println(number + " raised to the power " + power + " is " + result);

        } else {
            System.out.println("Please enter non-negative integers for number and power");
        }

        sc.close();
    }
}
