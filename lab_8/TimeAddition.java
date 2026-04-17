/*Write a program to add two different Time class’s objects. Time class contains 3
fields hours, Minute and Seconds. (Take input from user and assume user will
always enter a valid data, e.g. if Time1 is 02:55:55 and Time2 is 03:07:10 then
result is 06:03:05)(easy and basic)*/

class Time {
    int hours;
    int minutes;
    int seconds;

    // Parameterized constructor
    public Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    // Method to add two Time objects
    public Time add(Time other) {
        int totalSeconds = this.seconds + other.seconds;
        int totalMinutes = this.minutes + other.minutes + totalSeconds / 60;
        int totalHours = this.hours + other.hours + totalMinutes / 60;

        return new Time(totalHours % 24, totalMinutes % 60, totalSeconds % 60);
    }

    // Method to display the time
    public String toString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}

public class TimeAddition {
    public static void main(String[] args) {
        Time time1 = new Time(2, 55, 55);
        Time time2 = new Time(3, 7, 10);

        Time sum = time1.add(time2);

        System.out.println("Time 1: " + time1);
        System.out.println("Time 2: " + time2);
        System.out.println("Sum of Time: " + sum);
    }
}