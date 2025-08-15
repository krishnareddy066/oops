class TryCatchFinally {
    public static void main(String[] args) {
        try {
            int a = 10, b = 0, c;
            c = a / b;
        } catch (ArithmeticException e) {
            System.out.println("division by zero " + e);
        } finally {
            System.out.println("finally block elements");
        }
    }
}
