import java.util.*;

class Pat1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int i, j;
        System.out.println("Enter rows: ");

        for (i = 1; i <= 5; i++) {
            for (j = 1; j <= 5; j++) {
                if (i == 1 || j == 5 || i == 5 || j == 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}