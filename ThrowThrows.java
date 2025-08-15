class ThrowThrows {
    static void throwOne() throws IllegalAccessException {
        System.out.println("Inside throw one method");
        throw new IllegalAccessException("Custom error message");
    }

    public static void main(String[] args) {
        try {
            throwOne();
        } catch (IllegalAccessException e) {
            System.out.println("Caught " + e);
        }
    }
}
