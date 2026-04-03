
import java.util.Scanner;

class Cube {

    double height, width, depth;

    void setData(double h, double w, double d) {
        height = h;
        width = w;
        depth = d;
    }

    double getVolume() {
        return height * width * depth;
    }
}

public class CubeClass { 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Cube c1 = new Cube();
        Cube c2 = new Cube();

        System.out.println("Enter height, width and depth of Cube 1:");
        c1.setData(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

        System.out.println("Enter height, width and depth of Cube 2:");
        c2.setData(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

        System.out.println("\nVolume of Cube 1: " + c1.getVolume());
        System.out.println("Volume of Cube 2: " + c2.getVolume());
    }
}
