import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input salary and years of service
        double salary = sc.nextDouble();
        int yearsOfService = sc.nextInt();

        double bonus = 0.0;

        // Check for bonus eligibility
        if (yearsOfService > 5) {
            bonus = salary * 0.05; // 5% bonus
        }

        // Output
        System.out.println("The bonus amount is " + bonus);

        sc.close();
    }
}
