package arrays;

import java.util.Scanner;

public class negativeelement {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many element in this array : ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter array element : ");
            arr[i]  = sc.nextInt();
        }
        for (int i = 0; i <n ; i++) {
            if(arr[i]<0) System.out.println("negative element : "+arr[i]);
        }
    }
}