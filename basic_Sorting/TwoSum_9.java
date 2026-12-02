package basic_Sorting;

import java.util.Scanner;

public class TwoSum_9  {
    static void print(int[] arr) {
        for(int element : arr){
            System.out.print(element+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
        int []arr = {1,9,4,3,6,2,5,2};
        print(arr);
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int n= arr.length;
        int []ans=new int[2];
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j <n; j++) {
                if(arr[i]+arr[j]==target){
                    ans[0]=i;
                    ans[1]=j;
                }
            }
        }
        print(ans);
    }
}
