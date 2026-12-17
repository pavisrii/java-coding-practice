
public class Main {

    abstract static class Vehicle {

        abstract void start();

        void stop() {
            System.out.println("Vehicle stopped");
        }
    }

    static class Car extends Vehicle {

        @Override
        void start() {
            System.out.println("Car starts");
        }
    }

    public static void main(String[] args) {

        Vehicle v = new Car();

        v.start();
        v.stop();
    }
}
