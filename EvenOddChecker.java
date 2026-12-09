import java.util.Scanner;

/**
 * Task 3: Even/Odd Checker
 * Determines whether an integer is even or odd.
 */
public class EvenOddChecker {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a whole number.");
                return;
            }

            int number = scanner.nextInt();
            String result = (number % 2 == 0) ? "even" : "odd";
            System.out.println(number + " is " + result + ".");
        }
    }
}
