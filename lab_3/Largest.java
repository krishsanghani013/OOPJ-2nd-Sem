import java.util.Scanner;

class Largest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Largest of Three numbers");

        System.out.println("Enter first num:");
        int a = sc.nextInt();

        System.out.println("Enter Second num:");
        int b = sc.nextInt();

        System.out.println("Enter Third num:");
        int c = sc.nextInt();

        if (a > b && a > c) {
            System.out.println("A is largest");
        } else if (b > a && b > c) {
            System.out.println("B is largest");
        } else {
            System.out.println("C is largest");
        }

        sc.close();
    }
}