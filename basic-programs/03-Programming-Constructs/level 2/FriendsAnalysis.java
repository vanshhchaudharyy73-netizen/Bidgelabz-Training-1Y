import java.util.Scanner;

public class FriendsAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input ages
        System.out.println("Enter age of Amar:");
        int ageAmar = sc.nextInt();
        System.out.println("Enter age of Akbar:");
        int ageAkbar = sc.nextInt();
        System.out.println("Enter age of Anthony:");
        int ageAnthony = sc.nextInt();

        // Input heights
        System.out.println("Enter height of Amar:");
        int heightAmar = sc.nextInt();
        System.out.println("Enter height of Akbar:");
        int heightAkbar = sc.nextInt();
        System.out.println("Enter height of Anthony:");
        int heightAnthony = sc.nextInt();

        // Find youngest friend
        int minAge = Math.min(ageAmar, Math.min(ageAkbar, ageAnthony));
        String youngest = "";
        if (minAge == ageAmar) {
            youngest = "Amar";
        } else if (minAge == ageAkbar) {
            youngest = "Akbar";
        } else {
            youngest = "Anthony";
        }

        // Find tallest friend
        int maxHeight = Math.max(heightAmar, Math.max(heightAkbar, heightAnthony));
        String tallest = "";
        if (maxHeight == heightAmar) {
            tallest = "Amar";
        } else if (maxHeight == heightAkbar) {
            tallest = "Akbar";
        } else {
            tallest = "Anthony";
        }

        // Display results
        System.out.println("The youngest friend is " + youngest);
        System.out.println("The tallest friend is " + tallest);

        sc.close();
    }
}
