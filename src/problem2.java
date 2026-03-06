interface Vehicle {
    void start();   // interface method
}

class Car implements Vehicle {

    public void start() {
        System.out.println("Car is starting...");
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.start();
    }
}