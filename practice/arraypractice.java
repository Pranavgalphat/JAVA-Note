package practice;

import java.util.Scanner;

public class arraypractice {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many element present in the array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the " + (i + 1 )+ " element : ");
            arr[i] = sc.nextInt();
        }
        for(int element : arr){
            System.out.print(element);
        }
    }

}
