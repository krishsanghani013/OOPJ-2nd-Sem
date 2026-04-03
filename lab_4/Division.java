import java.util.Scanner;

class Division {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Marks and Division count");

        System.out.println("Enter 5 subject marks");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int e = sc.nextInt();

        System.out.println("Your Percentage is: " + (a + b + c + d + e) / 5);

        int percentage = (a + b + c + d + e) / 5;

        if (percentage >= 60) {
            System.out.println("First Division");
        } else if (percentage >= 45) {
            System.out.println("Second Division");
        } else if (percentage >= 33) {
            System.out.println("Third Division");
        } else {
            System.out.println("Fail");
        }

        sc.close();
    }
}