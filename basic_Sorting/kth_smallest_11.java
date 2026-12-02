package basic_Sorting;

import java.util.Scanner;

public class kth_smallest_11 {
    public static void print(int []arr){
        for(int element : arr){
            System.out.print(element+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
         int [] arr= {12,50,200,3,10,9};
         print(arr);
         int n = arr.length;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the kth index : ");
         int k = sc.nextInt();
        for (int i = 0; i <k ; i++) {
            int min = Integer.MAX_VALUE,mindx = -1;
            for (int j = i; j < n; j++) {
                if (arr[j] < min) {
                    min = arr[j];
                    mindx = j;
                }
            }
                int temp = arr[i];
                arr[i] = arr[mindx];
                arr[mindx] = temp;
            }

        print(arr);
        System.out.println(arr[k-1]);
    }
}
