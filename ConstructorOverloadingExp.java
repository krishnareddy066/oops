public class ConstructorOverloadingExp {
    int num1;
    int num2;
    String operation;

    // Default constructor
    public ConstructorOverloadingExp() {
        num1 = 0;
        num2 = 0;
        operation = "nothing";
    }

    // Constructor with one parameter
    public ConstructorOverloadingExp(int i) {
        num1 = i;
        num2 = 0;
        operation = "nothing";
    }

    // Constructor with two parameters
    public ConstructorOverloadingExp(int i, int j) {
        num1 = i;
        num2 = j;
        operation = "nothing";
    }

    // Constructor with three parameters
    public ConstructorOverloadingExp(int i, int j, String op) {
        num1 = i;
        num2 = j;
        operation = op;
    }

    public static void main(String[] args) {

        // Creating objects using different constructors
        ConstructorOverloadingExp obj1 = new ConstructorOverloadingExp();
        ConstructorOverloadingExp obj2 = new ConstructorOverloadingExp(6);
        ConstructorOverloadingExp obj3 = new ConstructorOverloadingExp(10, 11);
        ConstructorOverloadingExp obj4 = new ConstructorOverloadingExp(20, 30, "hello world");
        // Accessing the data members of objects
        System.out.println(obj1.num1 + " " + obj1.num2 + " " + obj1.operation);
        System.out.println(obj2.num1 + " " + obj2.num2 + " " + obj2.operation);
        System.out.println(obj3.num1 + " " + obj3.num2 + " " + obj3.operation);
        System.out.println(obj4.num1 + " " + obj4.num2 + " " + obj4.operation);
    }
}
