package arrays;

import java.util.Scanner;

public class arraybyuserinput {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter how many element in array : ");
        int n= sc.nextInt();
        int[] arr = new int[n];//array declaretion

        for (int i = 0; i <n ; i++) {
            System.out.print("Enter the "+(i)+" element of the array : ");
          arr [i]  = sc.nextInt();
        }

        for (int i = 0; i <n ; i++  ) {
            System.out.println(i+1+ " Element is "+arr[i] );
        }
    }
}