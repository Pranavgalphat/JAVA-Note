package practice;

import java.util.Scanner;

public class seaching {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array : ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter the " + (i + 1 )+ " element : ");
            arr[i]= sc.nextInt();
        }
        for(int element : arr){
            System.out.print(element);
        }
        int target = sc.nextInt();
        boolean flag = false ;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                flag = true;
                break;
            }
        }
            if(flag) System.out.println("target is present ");
            else System.out.println("target is not present ");

    }
}
