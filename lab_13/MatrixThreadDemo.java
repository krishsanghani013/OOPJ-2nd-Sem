
/*Write a complete multi-threaded program to meet following requirements:
a. Read matrix [A] m x n
b. Create m number of threads
c. Each thread computes summation of elements of one row, i.e. ith row of the matrix
is processed by ith thread. Where 0 <= i< m.
d. Print the results. */

import java.util.Scanner;

class MatrixThread extends Thread {
    private int[][] matrix;
    private int row;

    public MatrixThread(int[][] matrix, int row) {
        this.matrix = matrix;
        this.row = row;
    }

    public void run() {
        int sum = 0;
        for (int j = 0; j < matrix[row].length; j++) {
            sum += matrix[row][j];
        }
        System.out.println("Sum of row " + row + " is: " + sum);
    }
}

class MatrixThreadDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows (m): ");
        int m = sc.nextInt();
        System.out.println("Enter the number of columns (n): ");
        int n = sc.nextInt();

        int[][] matrix = new int[m][n];

        System.out.println("Enter the elements of the matrix: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        Thread[] threads = new Thread[m];
        for (int i = 0; i < m; i++) {
            threads[i] = new MatrixThread(matrix, i);
            threads[i].start();
        }

        for (int i = 0; i < m; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}