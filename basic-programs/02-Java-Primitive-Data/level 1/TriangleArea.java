import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {

        double base, height;
        Scanner input = new Scanner(System.in);

        // Taking input in inches
        base = input.nextDouble();
        height = input.nextDouble();

        double areaInSqInches = 0.5 * base * height;
        double areaInSqCm = areaInSqInches * 6.4516;

        System.out.println(
            "The area of triangle in square inches is " + areaInSqInches +
            " and in square centimeters is " + areaInSqCm
        );

        input.close();
    }
}
