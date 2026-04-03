import java.util.Scanner;

class Operator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" Operator precedence.");

        // int a = ;
        System.out.println("Value of a (10 + 20 * 30): " + 10 + 20 * 30);
        System.out.println("Value of a (10 + 20 * 30): " + 100 / 10 * 100);
        System.out.println("Value of a (10 + 20 * 30): " + 5 * 4 / 4 % 3);
        System.out.println("Value of a (10 + 20 * 30): " + (100 + 200 / 10 - 3 * 10));

        sc.close();
    }
}