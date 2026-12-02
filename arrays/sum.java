package arrays;

import java.util.Scanner;

public class sum {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int n = sc.nextInt();
        int sum =0 ;
        int[] arr = new int[n];
        for (int i = 0; i < n ; i++) {
            System.out.print("Enter element of the array : ");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            sum+=arr[i];
        }
        System.out.print("Sum of the array is "+sum);
    }
}
