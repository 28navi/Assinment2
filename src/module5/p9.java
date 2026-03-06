package module5;

class LifeCycleThread extends Thread {
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is RUNNING");
    }
}

public class p9 {
    public static void main(String[] args) {
        LifeCycleThread t1 = new LifeCycleThread();
        System.out.println(t1.getName() + " is in NEW state");
        t1.start();
        System.out.println(t1.getName() + " has been started");
    }
}