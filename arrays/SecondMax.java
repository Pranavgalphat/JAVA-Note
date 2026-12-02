package arrays;

import java.util.Scanner;

public class SecondMax {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of an array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];


        for (int i = 0; i <n; i++) {
            System.out.print("Enter the index " + i + " element : ");
            arr[i] = sc.nextInt();
        }


        System.out.print("Given array : ");
        for (int i = 0; i <n; i++) {
            System.out.print(arr[i]+" ");
        }
        int max = Integer.MIN_VALUE;
        int secmax = Integer.MIN_VALUE;

        //calculate max
        for (int i = 0; i <n; i++) {
            if(arr[i]>max) max=arr[i];
        }
        //calculate second max
        for (int i = 0; i <n; i++) {
            if(arr[i]>secmax  &&  arr[i]!=max) secmax=arr[i];
        }
        System.out.println();
        System.out.println("max element in the array is "+max);
        System.out.println("Second max element in the array is "+secmax);

    }
}