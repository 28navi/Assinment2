package module5;

class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running using Thread class.");
    }
}

public class p6 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}