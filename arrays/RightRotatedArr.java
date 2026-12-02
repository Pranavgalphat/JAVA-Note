package arrays;

import java.util.Scanner;

public class RightRotatedArr {
    static void reversearr(int[]arr,int i,int j) {
        while (i < j) {
            int tem = arr[i];
            arr[i] = arr[j];
            arr[j] = tem;
            i++;
            j--;
        }
    }
        static void main(String[] args) {
            System.out.println("Rotate the array to the right (anti clockwise direction)\n" +
                    " by d steps, where d is a positive integer.\n" +
                    " Do the mentioned change in the array in place.\n");
            int[] arr = {1,2,3,4,5,6,7,8,9,10};
            for(int ele : arr){
                System.out.print(ele+" ");
            }
            System.out.println();
            int n = arr.length;
            Scanner sc =new Scanner(System.in);
            System.out.print("Enter the index element where to rotated array : ");
            int d = sc.nextInt();
            d%=n;

            reversearr(arr,0,n-1);
            reversearr(arr,0,d-1 );
            reversearr(arr ,d,n-1);

            System.out.print("rotated array : ");
            for (int ele : arr) {
                System.out.print(ele + " ");
            }

        }
    }
