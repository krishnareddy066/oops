class practice {
    static void throwOne() throws IllegalAccessException {
        System.out.println("inside throw one method");
        throw new IllegalAccessException();
    }

    public static void main(String[] args) {
        try {
            throwOne();
        } catch (IllegalAccessException e) {
            System.out.println("caught :" + e);
        }
    }
}
