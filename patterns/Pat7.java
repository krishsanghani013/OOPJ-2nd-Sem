/*
      1
    2 1 2 
  3 2 1 2 3
4 3 2 1 2 3 4
*/

import java.util.Scanner;

class Pat7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows");
        int rows = sc.nextInt();
        
        for (int i = 1; i <= rows; i++) {

            for (int s = 1; s <= rows - i; s++) {
                System.out.print("  ");
            }

            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}