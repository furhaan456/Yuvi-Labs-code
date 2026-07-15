import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;


public class Table {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int n = readInt(scanner, "Enter array size (for N x N array): ", 1, Integer.MAX_VALUE);
        int[][] table = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                table[i][j] = 2 + 2 * random.nextInt(8);
            }
        }
        System.out.println("\nGenerated Table:");
        printTable(table, -1); 
        int target = readEvenInRange(scanner, "\nEnter a number to highlight (even number 2-16): ");
        System.out.println("\nTable with " + target + " highlighted:");
        printTable(table, target);

        int count = 0;
        for (int[] row : table) {
            for (int value : row) {
                if (value == target) {
                    count++;
                }
            }
        }
        System.out.println("\nThe number " + target + " occurred " + count + " time(s) in the table.");

        scanner.close();
    }
    private static void printTable(int[][] table, int highlight) {
        for (int[] row : table) {
            StringBuilder line = new StringBuilder();
            for (int value : row) {
                String cell;
                if (value == highlight) {
                    cell = "[" + value + "]";
                } else {
                    cell = " " + value + " ";
                }
                line.append(String.format("%-5s", cell));
            }
            System.out.println(line.toString());
        }
    }
    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < min || value > max) {
                    System.out.println("Please enter a value between " + min + " and " + max + ".");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: \"" + input + "\" is not a valid number. Please try again.");
            }
        }
    }
    private static int readEvenInRange(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value < 2 || value > 16) {
                    System.out.println("Out of range: please enter a number between 2 and 16.");
                    continue;
                }
                if (value % 2 != 0) {
                    System.out.println("Please enter an even number.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: \"" + input + "\" is not a valid number. Please try again.");
            }
        }
    }
}
