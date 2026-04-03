import java.util.Scanner;

class Circle {

    double radius;

    void setRadius(double r) {
        radius = r;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

public class CircleClass {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Circle c = new Circle();

        System.out.print("Enter radius: ");
        c.setRadius(sc.nextDouble());

        System.out.println("Area of Circle: " + c.area());
    }
}
