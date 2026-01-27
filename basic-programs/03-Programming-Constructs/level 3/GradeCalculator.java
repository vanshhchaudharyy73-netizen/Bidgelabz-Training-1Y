import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        float physics = sc.nextFloat();

        System.out.print("Enter Chemistry marks: ");
        float chemistry = sc.nextFloat();

        System.out.print("Enter Maths marks: ");
        float maths = sc.nextFloat();

        float average = (physics + chemistry + maths) / 3;
        float percentage = average;

        char grade;
        String remark;

        if (percentage >= 80) {
            grade = 'A';
            remark = "Level 4, above agency-normalized standards";
        } else if (percentage >= 70) {
            grade = 'B';
            remark = "Level 3, at agency-normalized standards";
        } else if (percentage >= 60) {
            grade = 'C';
            remark = "Level 2, below but approaching standards";
        } else if (percentage >= 50) {
            grade = 'D';
            remark = "Level 1, well below standards";
        } else if (percentage >= 40) {
            grade = 'E';
            remark = "Level 1, too below standards";
        } else {
            grade = 'R';
            remark = "Remedial standards";
        }

        System.out.println("\nAverage Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remark);

        sc.close();
    }
}