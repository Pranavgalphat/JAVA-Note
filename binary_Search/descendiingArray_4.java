package binary_Search;

import java.util.Scanner;

public class descendiingArray_4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr = {9,8,7,6,5,4,3,2,1};
        int n = arr.length;
        System.out.print("Enter the target : ");
        int target = sc.nextInt();
        int low = 0,high = n-1;
        while (low<=high){
            int mid = (low+high)/2;
            if(arr[mid]<target) high= mid-1;
            else if (arr[mid]>target) low = mid+1;
            else {//(arr[mid]==target)
                System.out.println(mid);
                break;
            }
        }
    }
}
