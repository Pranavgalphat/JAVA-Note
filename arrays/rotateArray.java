package arrays;

import java.util.Scanner;

public class rotateArray {
    static void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int tem = arr[i];
            arr[i] = arr[j];
            arr[j] = tem;
            i++;
            j--;
        }
    }

    static void main(String[] args) {
        System.out.println("Rotate the array to the left (counter-clockwise direction)\n" +
                " by d steps, where d is a positive integer.\n" +
                " Do the mentioned change in the array in place.\n");
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n = arr.length;
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rotating element : ");
        int d = sc.nextInt();
        d %= n;//this is used for minimise the no of iterretion

        reverse(arr, 0, d - 1);
        System.out.println("first step ");
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        reverse(arr, d, n - 1);
        System.out.println("second step ");
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        reverse(arr, 0, n - 1);
        System.out.println("third step : ");
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
        System.out.print("rotated array : ");
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
