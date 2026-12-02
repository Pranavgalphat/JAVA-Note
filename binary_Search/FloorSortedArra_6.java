package binary_Search;

import java.util.Scanner;
//Floor in a Sorted Array
//Given a sorted array arr[] and an integer x,
// find the index (0-based) of the largest element in arr[]
// that is less than or equal to x. This element is called the floor of x.
// If such an element does not exist, return -1.
public class FloorSortedArra_6 {
    public static void print(int[] arr) {
        for (int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        print(arr);
        Scanner sc = new Scanner(System.in );
        int n = arr.length;
        System.out.println("Enter the Element : ");
        int x = sc.nextInt();
        findFloor(arr,x);
        int idx = findFloor(arr,x);
        System.out.println(idx);
    }
        public static int findFloor(int[] arr, int x) {
            // code here
            int low = 0, high = arr.length-1,idx =-1;
            while(low<=high){
                int mid = (low+high)/2;
                if (arr[mid]>x) high = mid-1; //use for go left
                if(arr[mid]<=x){
                    idx = mid;
                    low = mid+1;
                }
            }
            return idx;
        }
    }
