import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step b: Input the number
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        // Step c: Initialize sum variable
        int sum = 0;

        // Step d: Loop from 1 to number-1
        for (int i = 1; i < number; i++) {
            // Step e & f: Check if i is a divisor and add to sum
            if (number % i == 0) {
                sum += i;
            }
        }

        // Step g & h: Check if sum of divisors is greater than the number
        if (sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }

        sc.close();
    }
}
