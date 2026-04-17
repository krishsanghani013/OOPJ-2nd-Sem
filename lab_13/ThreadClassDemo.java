/*Write a java multithread program using Thread class.*/

class MyThread1 extends Thread {
    public void run() {
        System.out.println("Thread 1 is running.");
    }
}

class MyThread2 implements Runnable {

    public void run() {
        System.out.println("Thread 2 is running.");
    }
}

public class ThreadClassDemo {
    public static void main(String[] args) {
        MyThread1 t1 = new MyThread1();
        t1.start();
        
        MyThread2 t2 = new MyThread2();
        Thread t = new Thread(t2);
        t.start();
    }
}
