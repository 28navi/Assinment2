final class FinalClass {
    void display() {
        System.out.println("This is a final class");
    }
}

// Trying to inherit FinalClass will cause an error
/*
class SubClass extends FinalClass {
    void show() {
        System.out.println("Trying to inherit final class");
    }
}
*/

class Problem9 {
    public static void main(String[] args) {
        FinalClass obj = new FinalClass();
        obj.display();
    }
}