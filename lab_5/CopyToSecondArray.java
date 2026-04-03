import java.util.Scanner;

class CopyToSecondArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array:");

        int n = sc.nextInt();
        int[] arr1 = new int[n];
        int[] arr2 = new int[n];

        System.out.println("Enter the elements of the first array:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.arraycopy(arr1, 0, arr2, 0, n);

        System.out.println("Elements of the second array:");
        for (int num : arr2) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}