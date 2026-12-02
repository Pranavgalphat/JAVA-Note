package arrays;

import java.util.Scanner;

public class product {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int n = sc.nextInt();
        int product =1 ;
        int[] arr = new int[n];
        for (int i = 0; i < n ; i++) {
            System.out.print("Enter element of the array : ");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            product*=arr[i];
        }
        System.out.print("Sum of the array is "+product);
    }
}