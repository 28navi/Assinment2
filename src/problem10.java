class Problem10 {

    // Static block
    static {
        System.out.println("Static block executed");
    }

    // Constructor
    Problem10() {
        System.out.println("Constructor executed");
    }

    public static void main(String[] args) {
        System.out.println("Main method started");

        // Creating objects
        Problem10 obj1 = new Problem10();
        Problem10 obj2 = new Problem10();
    }
}