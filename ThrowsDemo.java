import java.util.Scanner;

public class ThrowsDemo {

    // Method that declares it may throw an exception
    public static double divideNumbers(int numerator, int denominator) throws ArithmeticException {
        if (denominator == 0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return (double) numerator / denominator;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int numerator = scanner.nextInt();

            System.out.print("Enter another number: ");
            int denominator = scanner.nextInt();

            // Call the method that may throw an exception
            double result = divideNumbers(numerator, denominator);

            System.out.println("Result of division: " + result);

        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
        // finally {
        // // Close resources or perform cleanup (optional)
        // scanner.close();
        // System.out.println("Finally block: Scanner closed.");
        // }

        System.out.println("Program completed.");
    }
}
