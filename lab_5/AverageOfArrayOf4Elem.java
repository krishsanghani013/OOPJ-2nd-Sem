import java.util.Scanner;

class AverageOfArrayOf4Elem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Hello");

        System.out.println("Enter 4 elements of the array:");

        int[] arr = new int[4];
        for (int i = 0; i < 4; i++) {
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        double average = sum / 4.0;
        System.out.println("Average of the array elements: " + average);
        sc.close();
    }
}