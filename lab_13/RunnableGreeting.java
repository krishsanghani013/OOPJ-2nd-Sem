/*Write an application that executes two threads. One thread displays
"Good Morning" every 1000 milliseconds and another thread displays
"Good Afternoon" every 3000 milliseconds using Runnable interface.*/

class GoodMorning implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Good Morning");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

class GoodAfternoon implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Good Afternoon");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

public class RunnableGreeting {
    public static void main(String[] args) {
        Thread t1 = new Thread(new GoodMorning());
        Thread t2 = new Thread(new GoodAfternoon());

        t1.start();
        t2.start();
    }
}
