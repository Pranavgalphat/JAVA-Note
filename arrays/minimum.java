package arrays;

import java.util.Scanner;

public class minimum {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter array size :");
        int n =sc.nextInt();
        int min = Integer.MAX_VALUE;
        int[] arr = new int[n];
        for (int i = 0; i <n ; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n ; i++) {
            if(arr[i]<min) min=arr[i];
        }
        System.out.println(min);
    }
}
