
import java.util.Scanner;

class Clock {

    int hour;
    int min;

    Clock(int h, int m) {
        hour = h;
        min = m;
    }

    double calculateAngle() {
        hour = hour % 12;

        double hourAngle = (hour * 30) + (min * 0.5);
        double minuteAngle = min * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        return angle;
    }
}

public class ClockAngle {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour: ");
        int h = sc.nextInt();

        System.out.print("Enter minute: ");
        int m = sc.nextInt();

        Clock c = new Clock(h, m);

        System.out.println("Angle between hour and minute is: " + c.calculateAngle());
    }
}
