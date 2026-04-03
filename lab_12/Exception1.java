/*Write a program to demonstrate Arithmetic Exception and ArrayIndexOutOfBounds
Exception using try-catch block. */

public class Exception1 {
    public Exception1(String message) {
    }

    public static void main(String[] args) {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught an ArithmeticException: " + e.getMessage());
        }

        try {
            int[] arr = { 1, 2, 3, 4, 5 };
            int value = arr[10];
            System.out.println("Value: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}