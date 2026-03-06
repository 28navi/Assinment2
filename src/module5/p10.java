package module5;

class PrintNumbers {
    private int number = 1;
    private final int MAX = 10;

    synchronized void printOdd() {
        while (number < MAX) {
            while (number % 2 == 0) {
                try { wait(); } catch (InterruptedException e) {}
            }
            System.out.println("Odd: " + number);
            number++;
            notify();
        }
    }

    synchronized void printEven() {
        while (number <= MAX) {
            while (number % 2 != 0) {
                try { wait(); } catch (InterruptedException e) {}
            }
            System.out.println("Even: " + number);
            number++;
            notify();
        }
    }
}

public class p10 {
    public static void main(String[] args) {
        PrintNumbers pn = new PrintNumbers();

        Thread t1 = new Thread(() -> pn.printOdd());
        Thread t2 = new Thread(() -> pn.printEven());

        t1.start();
        t2.start();
    }
}