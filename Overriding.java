class Vehicle {
    void run() {
        System.out.println("vehicle is running");
    }
}

class Bike extends Vehicle {
    void run() {
        System.out.println("bike uis running");
    }

    public class Overriding {
        public static void main(String[] args) {
            Bike b = new Bike();
            b.run();
        }
    }
}
