package practice;

import java.util.Scanner;

public class PracticeArrays {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of the Arrays: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the value of the index "+(i)+"is ");
            arr [i] = sc.nextInt();
        }
        for(int ele :arr){
            System.out.println(ele+" ");
        }
    }
}
