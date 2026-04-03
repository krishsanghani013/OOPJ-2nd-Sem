/*
****
 ****
  ****
   ****
*/

import java.util.Scanner;

class Pat8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows");
        int rows = sc.nextInt();

        int cols = 4;
        for (int i = 0; i < rows; i++) {

            for (int s = 0; s < i; s++) {
                System.out.print(" ");
            }

            for (int j = 0; j < cols; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        sc.close();
    }
}