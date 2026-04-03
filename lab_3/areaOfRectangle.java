import java.util.*;

public class areaOfRectangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length and width of Rectangle:");

        int len = sc.nextInt();

        int wid = sc.nextInt();

        int area = len * wid;

        System.out.println("Area of Rectangle: " + area);

        sc.close();
    }
}
