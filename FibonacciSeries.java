import java.util.Scanner;

/**
 * Task 6: Fibonacci Series
 * Prints the requested number of terms in the Fibonacci sequence.
 * The maximum is limited to 93 terms so long values do not overflow.
 */
public class FibonacciSeries {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("How many Fibonacci terms would you like (1-93)? ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }

            int terms = scanner.nextInt();
            if (terms < 1 || terms > 93) {
                System.out.println("Please enter a number between 1 and 93.");
                return;
            }

            long first = 0;
            long second = 1;
            System.out.print("Fibonacci series: ");

            for (int i = 1; i <= terms; i++) {
                System.out.print(first);
                if (i < terms) {
                    System.out.print(" ");
                }

                // Avoid calculating an unnecessary next term after the last output.
                if (i < terms) {
                    long next = first + second;
                    first = second;
                    second = next;
                }
            }
            System.out.println();
        }
    }
}
