public class ThisDemo {

    private int intValue;
    private double doubleValue;
    private String stringValue;

    // Constructor with no parameters
    public ThisDemo() {
        // Using this() to invoke another constructor with parameters
        this(0, 0.0, "Default");
        System.out.println("Default Constructor");
    }

    // Constructor with three parameters
    public ThisDemo(int i, double j, String Value) {
        // Assigning values using this to differentiate instance variables and parameters
        this.intValue = i;
        this.doubleValue = j;
        this.stringValue = Value;
        System.out.println("Constructor with parameters: " + intValue + ", " + doubleValue + ", " + stringValue);
    }

    // Method to display the values
    public void displayValues() {
        System.out.println("Values krishna: " + intValue + ", " + doubleValue + ", " + stringValue);
    }

    public static void main(String[] args) {
        // Creating an object and calling different constructors and methods
        ThisDemo obj1 = new ThisDemo();
        ThisDemo obj2 = new ThisDemo(10, 20.5, "Hello");

        // Calling a method to display the values
        obj1.displayValues();
        obj2.displayValues();
    }
}
