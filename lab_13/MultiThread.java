/*Write a java program that implements a multi-thread application that has
three threads. First thread generates random integer every 1 second and if
the value is even, second thread computes the square of the number and
prints. If the value is odd, the third thread will print the value of cube of
the number. */

import java.util.Random;

// Thread 1: Generates random number every 1 second
class NumberGenerator extends Thread {
    public void run() {
        Random r = new Random();

        while (true) {
            int num = r.nextInt(100); // generate number between 0–99
            System.out.println("Generated Number: " + num);

            if (num % 2 == 0) {
                new SquareThread(num).start();
            } else {
                new CubeThread(num).start();
            }

            try {
                Thread.sleep(1000); // wait for 1 second
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Thread 2: Computes square if number is even
class SquareThread extends Thread {
    int number;

    SquareThread(int num) {
        number = num;
    }

    public void run() {
        System.out.println("Square of " + number + " = " + (number * number));
    }
}

// Thread 3: Computes cube if number is odd
class CubeThread extends Thread {
    int number;

    CubeThread(int num) {
        number = num;
    }

    public void run() {
        System.out.println("Cube of " + number + " = " + (number * number * number));
    }
}

// Main class
class MultiThreadDemo {
    public static void main(String args[]) {
        NumberGenerator t1 = new NumberGenerator();
        t1.start();
    }
}