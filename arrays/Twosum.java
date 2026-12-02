package arrays;

import java.util.Scanner;

public class Twosum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the index " + i + " element : ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Given element : ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("Enter the value of target :");
        int target = sc.nextInt();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    flag = true; // true means target is found
                    break;
                }
            }
        }
        if (flag) System.out.println("Target exists in array");
        else System.out.println("Target does not exist in array");
    }
}