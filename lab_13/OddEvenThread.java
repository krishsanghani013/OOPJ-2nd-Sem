/*Write a program to create two threads, one thread will print odd numbers
and second thread will print even numbers between 1 to 20.*/

class OddThread extends Thread {
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println("Odd Number: " + i);
            }
        }
    }
}

class EvenThread extends Thread {
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("Even Number: " + i);
            }
        }
    }
}

public class OddEvenThread {
    public static void main(String[] args) {
        OddThread t1 = new OddThread();
        EvenThread t2 = new EvenThread();

        t1.start();
        t2.start();
    }
}
