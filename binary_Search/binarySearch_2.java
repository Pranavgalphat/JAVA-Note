package binary_Search;

public class binarySearch_2 {
    public static int binarysearch(int[] arr, int k) {
        // Code Here
        int n = arr.length;
        int low = 0, high = n-1,idx = -1;
        while(low<=high){
            int mid = (low + high) / 2;
            if(arr[mid]<k) low = mid+1;
            else if(arr[mid]>k) high = mid-1;
            else {
                idx = mid ;
                high = mid-1 ;  // for first Occurrence
                // low = mid +1; // for last occurrence
            }
        }
        return idx;
    }
    static void main(String[] args) {
        int []arr = {1, 1, 1, 1, 2};
        int k = 2;
        binarysearch(arr,k);
        int idx = binarysearch(arr,k);
        System.out.println(idx);
    }
}
