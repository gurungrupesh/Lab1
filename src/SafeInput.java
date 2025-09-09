import java.util.Scanner;

/**
 * Utility class for safe console input.
 */
public class SafeInput {

    private static Scanner scanner = new Scanner(System.in);

    /**
     * Gets a non-empty string from the user.
     * @param prompt the prompt message
     * @return a valid non-empty string
     */
    public static String getNonEmptyString(String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = scanner.nextLine().trim();
        } while (input.isEmpty());
        return input;
    }

    /**
     * Gets an integer within a specified range.
     * @param prompt the prompt message
     * @param min minimum value
     * @param max maximum value
     * @return a valid integer within range
     */
    public static int getRangedInt(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt + " [" + min + "-" + max + "]: ");
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.nextLine(); // consume invalid input
            }
            System.out.println("Invalid input. Try again.");
        }
    }
}
