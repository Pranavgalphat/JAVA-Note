
package arrays;

public class missingEle {
    public static int printmissing(int arr[]){
        int n= arr.length+1;// total number of element in array is n+1
        // but we find missing element that why we use arr.length+1.
        int sum = n*(n+1)/2;// this is the mathematical formula to find sum of n no.
        int arraysum= 0;                                 // n*(n-d)/2.
        for(int ele : arr){
            arraysum+=ele;
        }
        int missing = sum-arraysum;
        return missing;
    }
    static void main(String[] args) {
        System.out.println("You are given an array arr[] of size n - 1 \n " +
                "that contains distinct integers in the range from 1 to n (inclusive).\n" +
                " This array represents a permutation of the integers\n" +
                " from 1 to n with one element missing.\n" +
                " Your task is to identify\n" +
                " and return the missing element.\n");
        int [] arr = {1,2,3,4,5,6,7,9,10};
        for (int ele : arr){
            System.out.print(ele+" ");
            System.out.println();
        }
        System.out.println("missing element in this array is "+printmissing(arr));
    }
}