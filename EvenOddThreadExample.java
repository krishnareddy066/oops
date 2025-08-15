class NumberPrinter {
    // Synchronized method to print even numbers
    synchronized void printEven(int max) {
        for (int i = 2; i <= max; i += 2) {
            System.out.println("Even: " + i);
            try {
                Thread.sleep(300); // Simulate some processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Synchronized method to print odd numbers
    synchronized void printOdd(int max) {
        for (int i = 1; i <= max; i += 2) {
            System.out.println("Odd: " + i);
            try {
                Thread.sleep(300); // Simulate some processing time
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class EvenOddThreadExample {
    public static void main(String[] args) {
        final NumberPrinter numberPrinter = new NumberPrinter();
        final int maxNumber = 10;

        // Create a thread for printing even numbers
        Thread evenThread = new Thread(() -> numberPrinter.printEven(maxNumber));

        // Create a thread for printing odd numbers
        Thread oddThread = new Thread(() -> numberPrinter.printOdd(maxNumber));

        // Start both threads
        evenThread.start();
        oddThread.start();
    }
}
