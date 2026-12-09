import java.util.Scanner;

/**
 * Task 9: Array Operations
 * Reads integer values into an array and calculates their sum and average.
 */
public class ArrayOperations {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("How many numbers do you want to enter (1-100)? ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }

            int size = scanner.nextInt();
            if (size < 1 || size > 100) {
                System.out.println("Array size must be between 1 and 100.");
                return;
            }

            int[] numbers = new int[size];
            long sum = 0;

            for (int i = 0; i < size; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter integers only.");
                    return;
                }
                numbers[i] = scanner.nextInt();
                sum += numbers[i];
            }

            System.out.print("Array elements: ");
            for (int number : numbers) {
                System.out.print(number + " ");
            }

            double average = (double) sum / size;
            System.out.println("\nSum: " + sum);
            System.out.printf("Average: %.2f%n", average);
        }
    }
}
