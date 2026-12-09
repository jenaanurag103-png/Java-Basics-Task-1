import java.util.Scanner;

/**
 * Task 10: Circle Operations
 * Calculates a circle's circumference and area using reusable methods.
 */
public class CircleOperations {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the circle radius: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric radius.");
                return;
            }

            double radius = scanner.nextDouble();
            if (!Double.isFinite(radius) || radius < 0) {
                System.out.println("Radius must be a finite, non-negative number.");
                return;
            }

            System.out.printf("Circumference: %.2f%n", calculateCircumference(radius));
            System.out.printf("Area: %.2f%n", calculateArea(radius));
        }
    }

    static double calculateCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    static double calculateArea(double radius) {
        return Math.PI * radius * radius;
    }
}
