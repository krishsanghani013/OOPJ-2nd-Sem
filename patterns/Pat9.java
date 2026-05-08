/*
     *
    * *
   * * *
  * * * *
   * * *
    * *
     *
*/

import java.util.Scanner;

class Pat9 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows");
        int rows = sc.nextInt();

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < rows - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= rows - i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        sc.close();
    }
}