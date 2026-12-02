package binary_Search;

public class PeakInMountain_5 {
    static void main(String[] args) {
        int[] arr = {24, 69, 100, 99, 79, 78};
        peakInMountain(arr);
        int mid = peakInMountain(arr);
        System.out.println("peak index in a mountain Array : "+mid);
    }
    static int peakInMountain(int[]arr) {

          int low = 1,high = arr.length-2;// because frist and last never peak
        while (low<=high) {
        int mid = (low + high)/2;
        if(arr[mid]>arr[mid-1]&& arr[mid]>arr[mid+1]) return mid ;
        else if(arr[mid]>arr[mid-1]&&arr[mid]<arr[mid+1]) low = mid+1;
        else high = mid-1;

        }
        return 34567;
    }
}