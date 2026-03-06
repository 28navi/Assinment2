package module5;

class Counter {
    int count = 0;

    synchronized void increment() {
        count++;
    }
}

class MyThreadSync extends Thread {
    Counter counter;
    MyThreadSync(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for(int i = 0; i < 1000; i++) {
            counter.increment();
        }
    }
}

public class p8 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Thread t1 = new MyThreadSync(counter);
        Thread t2 = new MyThreadSync(counter);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Final count: " + counter.count);
    }
}