import java.util.Scanner;

/**
 * Task 2: Temperature Converter
 * Converts a temperature from Fahrenheit to Celsius.
 */
public class TemperatureConverter {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter temperature in Fahrenheit: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric temperature.");
                return;
            }

            double fahrenheit = scanner.nextDouble();
            double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;

            System.out.printf("%.2f F = %.2f C%n", fahrenheit, celsius);
        }
    }
}
