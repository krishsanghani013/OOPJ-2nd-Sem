import java.util.Scanner;

class Calculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // System.out.println("Hello");
        System.out.println("Calculator Program");

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter Second number");
        int b = sc.nextInt();

        System.out.println("Enter + or - or * or /");
        char c = sc.next().charAt(0);

        switch (c) {
            case '+':
                System.out.println("A + B = " + (a + b));
                break;
            case '-':
                System.out.println("A + B = " + (a - b));
                break;
            case '*':
                System.out.println("A + B = " + (a * b));
                break;
            case '/':
                System.out.println("A + B = " + (a / b));
                break;
        }

        sc.close();
    }
}