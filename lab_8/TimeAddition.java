import java.util.Scanner;

class Time {
    int hours;
    int minutes;
    int seconds;
    
    Time(int h, int m, int s) {
        this.hours = h;
        this.minutes = m;
        this.seconds = s;
    }
    
    Time addTime(Time t1, Time t2) {
        int totalSeconds = t1.seconds + t2.seconds;
        int totalMinutes = t1.minutes + t2.minutes + (totalSeconds / 60);
        int totalHours = t1.hours + t2.hours + (totalMinutes / 60);
        
        int remainingSeconds = totalSeconds % 60;
        int remainingMinutes = totalMinutes % 60;
        
        Time result = new Time(totalHours, remainingMinutes, remainingSeconds);
        return result;
    }
    
    void displayTime() {
        System.out.printf("%02d:%02d:%02d\n", hours, minutes, seconds);
    }
}

public class TimeAddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Time 1 (hours minutes seconds):");
        int h1 = sc.nextInt();
        int m1 = sc.nextInt();
        int s1 = sc.nextInt();
        
        System.out.println("Enter Time 2 (hours minutes seconds):");
        int h2 = sc.nextInt();
        int m2 = sc.nextInt();
        int s2 = sc.nextInt();
        
        Time time1 = new Time(h1, m1, s1);
        Time time2 = new Time(h2, m2, s2);
        
        Time timeObj = new Time(0, 0, 0);
        Time result = timeObj.addTime(time1, time2);
        
        System.out.println("\nTime 1: ");
        time1.displayTime();
        
        System.out.println("Time 2: ");
        time2.displayTime();
        
        System.out.println("Result: ");
        result.displayTime();
        
        sc.close();
    }
}
