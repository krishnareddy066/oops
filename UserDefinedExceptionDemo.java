import java.util.Scanner;

// User-defined exception class
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class UserDefinedExceptionDemo {

    // Method that may throw a user-defined exception
    public static int squareOfPositiveNumber(int num) throws NegativeNumberException {
        if (num < 0) {
            throw new NegativeNumberException("Negative numbers are not allowed.");
        }
        return num * num;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int inputNumber = scanner.nextInt();

            // Call the method that may throw a user-defined exception
            int result = squareOfPositiveNumber(inputNumber);

            System.out.println("Square of the number: " + result);

        } catch (NegativeNumberException e) {
            System.out.println("NegativeNumberException caught: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            // Close resources or perform cleanup (optional)
            scanner.close();
            System.out.println("Finally block: Scanner closed.");
        }

        System.out.println("Program completed.");
    }
}
