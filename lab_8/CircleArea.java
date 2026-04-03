import java.util.*;

public class CircleArea {
    static final double PI = 3.14159;

    static double calculateArea(double radius) {
        return PI * radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double radius;

        System.out.println("Enter Radius: ");
        radius = sc.nextDouble();

        double area = calculateArea(radius);

        System.out.println("Area of circle " + radius + " is: " + area);

        sc.close();
    }
}
