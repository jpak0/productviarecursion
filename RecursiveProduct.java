import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

/**
 * RecursiveProduct - IMPROVED VERSION (Module 7 Portfolio Milestone)
 * CSC372 - Originally from Module 5 Critical Thinking
 *
 * IMPROVEMENTS OVER ORIGINAL VERSION:
 * ====================================
 * 1. REFACTORED CODE STRUCTURE:
 *    - Separated concerns into distinct methods
 *    - Better organization with clear method responsibilities
 *    - Improved modularity and maintainability
 *
 * 2. MULTIPLE RECURSIVE APPROACHES:
 *    - Traditional recursion (original approach)
 *    - Tail recursion optimization
 *    - Array-based recursion for flexibility
 *
 * 3. ENHANCED INPUT VALIDATION:
 *    - Robust error handling for invalid inputs
 *    - Type checking with try-catch blocks
 *    - User-friendly error messages
 *
 * 4. IMPROVED USER INTERFACE:
 *    - Clear prompts and instructions
 *    - Formatted output with visual separators
 *    - Professional presentation
 *
 * 5. ADDITIONAL FEATURES:
 *    - Support for variable number of inputs
 *    - Multiple test cases demonstration
 *    - Performance comparison between approaches
 *
 * 6. BETTER DOCUMENTATION:
 *    - Comprehensive JavaDoc comments
 *    - Inline comments explaining logic
 *    - Clear method signatures
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class RecursiveProduct {

    /**
     * Main method - Entry point of the program
     * Demonstrates all recursive approaches with multiple test cases
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        printHeader();

        // Main program loop
        boolean continueProgram = true;
        while (continueProgram) {
            printMenu();
            int choice = getMenuChoice(scanner);

            switch (choice) {
                case 1:
                    runInteractiveMode(scanner);
                    break;
                case 2:
                    runDemonstrationMode();
                    break;
                case 3:
                    runComparisonMode();
                    break;
                case 4:
                    runPerformanceTest();
                    break;
                case 5:
                    continueProgram = false;
                    System.out.println("\nThank you for using Recursive Product Calculator!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (continueProgram && choice >= 1 && choice <= 4) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    // ========================================================================
    // IMPROVEMENT #1: REFACTORED INTO SEPARATE METHODS
    // Original version had all code in main method
    // New version uses modular approach with clear separation of concerns
    // ========================================================================

    /**
     * Runs interactive mode where user enters 5 numbers
     * IMPROVEMENT: Separated user interaction into dedicated method
     *
     * @param scanner Scanner object for user input
     */
    private static void runInteractiveMode(Scanner scanner) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("INTERACTIVE MODE - Enter Your Five Numbers");
        System.out.println("=".repeat(70));

        double[] numbers = getUserNumbers(scanner, 5);

        if (numbers != null) {
            displayResults(numbers);
        }
    }

    /**
     * Runs demonstration mode with predefined test cases
     * IMPROVEMENT: Added automated testing capability
     */
    private static void runDemonstrationMode() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMONSTRATION MODE - Predefined Test Cases");
        System.out.println("=".repeat(70));

        // Test Case 1: Positive integers
        System.out.println("\nTest Case 1: Positive Integers");
        double[] test1 = {2, 3, 4, 5, 6};
        displayResults(test1);

        // Test Case 2: Mixed positive and negative
        System.out.println("\nTest Case 2: Mixed Positive and Negative");
        double[] test2 = {-2, 3, -4, 5, 1};
        displayResults(test2);

        // Test Case 3: Including zero
        System.out.println("\nTest Case 3: Including Zero");
        double[] test3 = {10, 5, 0, 3, 7};
        displayResults(test3);

        // Test Case 4: Decimal numbers
        System.out.println("\nTest Case 4: Decimal Numbers");
        double[] test4 = {1.5, 2.5, 3.0, 2.0, 1.2};
        displayResults(test4);
    }

    /**
     * Compares different recursive approaches
     * IMPROVEMENT: Added multiple implementation strategies
     */
    private static void runComparisonMode() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("COMPARISON MODE - Different Recursive Approaches");
        System.out.println("=".repeat(70));

        double[] numbers = {2, 3, 4, 5, 6};

        System.out.println("\nInput Numbers: " + arrayToString(numbers));
        System.out.println("-".repeat(70));

        // Approach 1: Traditional Recursion
        double result1 = calculateProductTraditional(numbers, 0);
        System.out.println("Approach 1 - Traditional Recursion: " + result1);

        // Approach 2: Tail Recursion
        double result2 = calculateProductTailRecursive(numbers, 0, 1.0);
        System.out.println("Approach 2 - Tail Recursion: " + result2);

        // Approach 3: Divide and Conquer
        double result3 = calculateProductDivideConquer(numbers, 0, numbers.length - 1);
        System.out.println("Approach 3 - Divide and Conquer: " + result3);

        System.out.println("-".repeat(70));
        System.out.println("All approaches produce the same result: " +
                         (result1 == result2 && result2 == result3 ? "✓ VERIFIED" : "✗ ERROR"));
    }

    /**
     * Runs performance test comparing approaches
     * IMPROVEMENT: Added performance analysis capability
     */
    private static void runPerformanceTest() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("PERFORMANCE TEST - Efficiency Comparison");
        System.out.println("=".repeat(70));

        // Create larger test array
        double[] largeArray = new double[1000];
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = 1.001;  // Small values to avoid overflow
        }

        System.out.println("\nTesting with " + largeArray.length + " numbers...\n");

        // Test Traditional Recursion
        long start1 = System.nanoTime();
        double result1 = calculateProductTraditional(largeArray, 0);
        long end1 = System.nanoTime();

        // Test Tail Recursion
        long start2 = System.nanoTime();
        double result2 = calculateProductTailRecursive(largeArray, 0, 1.0);
        long end2 = System.nanoTime();

        // Test Divide and Conquer
        long start3 = System.nanoTime();
        double result3 = calculateProductDivideConquer(largeArray, 0, largeArray.length - 1);
        long end3 = System.nanoTime();

        System.out.println("Traditional Recursion: " + (end1 - start1) + " nanoseconds");
        System.out.println("Tail Recursion: " + (end2 - start2) + " nanoseconds");
        System.out.println("Divide and Conquer: " + (end3 - start3) + " nanoseconds");

        System.out.println("\nNote: Performance may vary based on JVM optimization");
    }

    // ========================================================================
    // IMPROVEMENT #2: MULTIPLE RECURSIVE APPROACHES
    // Original version had only one recursive method
    // New version demonstrates three different recursive strategies
    // ========================================================================

    /**
     * APPROACH 1: Traditional Recursion (Original Method - Improved)
     * Calculates product using standard recursive approach
     *
     * IMPROVEMENTS:
     * - Added index parameter for array flexibility
     * - Better base case handling
     * - Clearer logic flow
     *
     * Base case: When index reaches end of array, return 1
     * Recursive case: Multiply current number by product of remaining numbers
     *
     * @param numbers array of numbers
     * @param index current position in array
     * @return product of numbers from index to end
     */
    public static double calculateProductTraditional(double[] numbers, int index) {
        // Base case: reached end of array
        if (index >= numbers.length) {
            return 1.0;
        }

        // Recursive case: current number * product of rest
        return numbers[index] * calculateProductTraditional(numbers, index + 1);
    }

    /**
     * APPROACH 2: Tail Recursion (NEW - Advanced Technique)
     * Uses accumulator parameter to enable tail call optimization
     *
     * ADVANTAGE: Can be optimized by compiler to iterative form
     * More memory efficient for large datasets
     *
     * @param numbers array of numbers
     * @param index current position
     * @param accumulator running product
     * @return final product
     */
    public static double calculateProductTailRecursive(double[] numbers, int index, double accumulator) {
        // Base case: processed all numbers
        if (index >= numbers.length) {
            return accumulator;
        }

        // Tail recursive call: multiply accumulator and continue
        return calculateProductTailRecursive(numbers, index + 1, accumulator * numbers[index]);
    }

    /**
     * APPROACH 3: Divide and Conquer (NEW - Algorithm Design Pattern)
     * Splits array in half recursively, then combines results
     *
     * ADVANTAGE: Demonstrates divide-and-conquer paradigm
     * Similar to merge sort approach
     *
     * @param numbers array of numbers
     * @param left left boundary (inclusive)
     * @param right right boundary (inclusive)
     * @return product of numbers in range [left, right]
     */
    public static double calculateProductDivideConquer(double[] numbers, int left, int right) {
        // Base case: single element
        if (left == right) {
            return numbers[left];
        }

        // Base case: two elements
        if (left + 1 == right) {
            return numbers[left] * numbers[right];
        }

        // Divide: split array in half
        int mid = left + (right - left) / 2;

        // Conquer: recursively calculate products of both halves
        double leftProduct = calculateProductDivideConquer(numbers, left, mid);
        double rightProduct = calculateProductDivideConquer(numbers, mid + 1, right);

        // Combine: multiply the two products
        return leftProduct * rightProduct;
    }

    // ========================================================================
    // IMPROVEMENT #3: ENHANCED INPUT VALIDATION
    // Original version had minimal error handling
    // New version has robust validation and user-friendly error messages
    // ========================================================================

    /**
     * Gets numbers from user with comprehensive validation
     * IMPROVEMENT: Robust error handling and input validation
     *
     * @param scanner Scanner for input
     * @param count number of values to get
     * @return array of validated numbers, or null if user cancels
     */
    private static double[] getUserNumbers(Scanner scanner, int count) {
        double[] numbers = new double[count];

        System.out.println("\nEnter " + count + " numbers (type 'cancel' to abort):");

        for (int i = 0; i < count; i++) {
            boolean validInput = false;

            while (!validInput) {
                try {
                    System.out.print("Number " + (i + 1) + ": ");

                    // Check for cancel command
                    if (scanner.hasNext("cancel")) {
                        scanner.next();
                        System.out.println("Operation cancelled.");
                        return null;
                    }

                    numbers[i] = scanner.nextDouble();
                    validInput = true;

                } catch (InputMismatchException e) {
                    System.out.println("  ✗ Invalid input. Please enter a valid number.");
                    scanner.next(); // Clear invalid input
                }
            }
        }

        return numbers;
    }

    /**
     * Gets menu choice with validation
     * IMPROVEMENT: Dedicated method for menu input validation
     *
     * @param scanner Scanner for input
     * @return valid menu choice
     */
    private static int getMenuChoice(Scanner scanner) {
        while (true) {
            try {
                System.out.print("\nEnter your choice (1-5): ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.println("Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
            }
        }
    }

    // ========================================================================
    // IMPROVEMENT #4: IMPROVED USER INTERFACE
    // Original version had basic console output
    // New version has professional formatting and clear presentation
    // ========================================================================

    /**
     * Displays comprehensive results for given numbers
     * IMPROVEMENT: Enhanced output formatting with multiple details
     *
     * @param numbers array of numbers to process
     */
    private static void displayResults(double[] numbers) {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("INPUT: " + arrayToString(numbers));
        System.out.println("-".repeat(70));

        // Calculate using traditional recursion
        double product = calculateProductTraditional(numbers, 0);

        // Display step-by-step calculation
        System.out.println("\nStep-by-step calculation:");
        System.out.print("  ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(" × ");
            }
        }
        System.out.println(" = " + product);

        // Display recursive call trace
        System.out.println("\nRecursive call trace:");
        displayRecursiveTrace(numbers, 0, "");

        System.out.println("\nFINAL RESULT: " + product);
        System.out.println("-".repeat(70));
    }

    /**
     * Displays recursive call trace for educational purposes
     * IMPROVEMENT: NEW feature to visualize recursion
     *
     * @param numbers array of numbers
     * @param index current index
     * @param indent indentation for visual hierarchy
     */
    private static void displayRecursiveTrace(double[] numbers, int index, String indent) {
        if (index >= numbers.length) {
            System.out.println(indent + "→ Base case reached, return 1.0");
            return;
        }

        System.out.println(indent + "→ calculateProduct([...], " + index +
                         ") = " + numbers[index] + " × calculateProduct([...], " + (index + 1) + ")");
        displayRecursiveTrace(numbers, index + 1, indent + "  ");
    }

    /**
     * Converts array to formatted string
     * IMPROVEMENT: Utility method for consistent formatting
     *
     * @param numbers array to convert
     * @return formatted string representation
     */
    private static String arrayToString(double[] numbers) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < numbers.length; i++) {
            sb.append(numbers[i]);
            if (i < numbers.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Prints program header
     * IMPROVEMENT: Professional branding and version information
     */
    private static void printHeader() {
        System.out.println("\n╔═══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                               ║");
        System.out.println("║        RECURSIVE PRODUCT CALCULATOR - IMPROVED v2.0           ║");
        System.out.println("║        CSC372 - Module 7 Portfolio Milestone                  ║");
        System.out.println("║        (Revised from Module 5 Critical Thinking)              ║");
        System.out.println("║                                                               ║");
        System.out.println("║        Author: Joseph Pak                                     ║");
        System.out.println("║                                                               ║");
        System.out.println("╚═══════════════════════════════════════════════════════════════╝");
    }

    /**
     * Prints main menu
     * IMPROVEMENT: Menu-driven interface for better user experience
     */
    private static void printMenu() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(70));
        System.out.println("1. Interactive Mode - Enter your own 5 numbers");
        System.out.println("2. Demonstration Mode - View predefined test cases");
        System.out.println("3. Comparison Mode - See different recursive approaches");
        System.out.println("4. Performance Test - Compare efficiency of approaches");
        System.out.println("5. Exit");
    }
}
