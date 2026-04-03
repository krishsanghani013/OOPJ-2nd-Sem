
import java.util.Scanner;

class MeterToFeet {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double meter = sc.nextDouble();
        double feet = meter * 3.28084;
        System.out.println(feet);
    }
}
