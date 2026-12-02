package arrays;

import java.util.Scanner;

public class LinearSearch {
     static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter the size of array  : ");
         int n= sc.nextInt();
        int[] arr = new int[n];
         for (int i = 0; i <n ; i++) {
             arr[i] = sc.nextInt();
         }
         System.out.print("Enter searching element : ");

        int target = sc.nextInt();

        boolean flag = false; // false means target is not in array

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                flag = true; // true means target is found
                break;
            }
        }
        if (flag) System.out.println("Target exists in array");
        else System.out.println("Target does not exist in array");
    }
}
