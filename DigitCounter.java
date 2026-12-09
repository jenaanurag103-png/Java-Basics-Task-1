import java.util.Scanner;

/**
 * Task 5: Digit Counter
 * Counts the digits in an integer using a while loop.
 */
public class DigitCounter {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            if (!scanner.hasNextLong()) {
                System.out.println("Invalid input. Please enter a whole number in the long range.");
                return;
            }

            long number = scanner.nextLong();
            long remaining = Math.abs(number);
            int count = (number == 0) ? 1 : 0;

            while (remaining > 0) {
                remaining /= 10;
                count++;
            }

            System.out.println("Total digits: " + count);
        }
    }
}
