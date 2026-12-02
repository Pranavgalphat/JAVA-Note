package arrays;

import java.util.Scanner;

public class outputinputArray {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
//        int[] arr ={5,-8,2,67,43,-97,87};
//        int n= arr.length;// index 0 to n-1
//        for (int i = 0; i < n; i++) {
//            System.out.print(arr[i]+" ");
//        }
        int[] arr=new int[7];
        //defalt value
        for (int i = 0; i <7 ; i++) {
            System.out.print(arr[i]+" ");
        }
        //input
        for (int i = 0; i <7 ; i++) {
            System.out.print("Enter the "+(i+1)+" element : ");
           arr[i]= sc.nextInt();
        }
        for (int i = 0; i < 7; i++) {
            System.out.print(arr[i]+" ");

        }
    }
}
