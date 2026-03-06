
class Problem7 {

    public void finalize() {
        System.out.println("Garbage collection performed");
    }

    public static void main(String[] args) {

        Problem7 obj1 = new Problem7();
        Problem7 obj2 = new Problem7();

        obj1 = null;
        obj2 = null;

        System.gc();   // Request JVM to run Garbage Collector
    }
}