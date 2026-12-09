import java.util.Scanner;

/**
 * Task 7: Prime Number Checker
 * Checks primality by testing divisors up to the square root of the number.
 */
public class PrimeChecker {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            if (!scanner.hasNextLong()) {
                System.out.println("Invalid input. Please enter a whole number.");
                return;
            }

            long number = scanner.nextLong();
            boolean isPrime = number >= 2;

            // i <= number / i avoids possible overflow from i * i.
            for (long i = 2; isPrime && i <= number / i; i++) {
                if (number % i == 0) {
                    isPrime = false;
                }
            }

            System.out.println(number + (isPrime ? " is prime." : " is not prime."));
        }
    }
}
