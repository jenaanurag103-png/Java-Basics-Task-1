import java.util.Scanner;

/**
 * Task 8: Day Finder
 * Maps numbers 1-7 to weekdays, starting with Monday.
 */
public class DayFinder {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a day number (1=Monday, 7=Sunday): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer from 1 to 7.");
                return;
            }

            int day = scanner.nextInt();
            String dayName = switch (day) {
                case 1 -> "Monday";
                case 2 -> "Tuesday";
                case 3 -> "Wednesday";
                case 4 -> "Thursday";
                case 5 -> "Friday";
                case 6 -> "Saturday";
                case 7 -> "Sunday";
                default -> null;
            };

            if (dayName == null) {
                System.out.println("Invalid day number. Enter a value from 1 to 7.");
            } else {
                System.out.println("Day: " + dayName);
            }
        }
    }
}
