abstract class Shape {
    abstract void display();   // abstract method
}

class Circle extends Shape {

    void display() {
        System.out.println("This is a Circle shape.");
    }

    public static void main(String[] args) {
        Circle c = new Circle();
        c.display();
    }
}