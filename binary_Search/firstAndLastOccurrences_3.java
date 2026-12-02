package binary_Search;

public class firstAndLastOccurrences_3 {
    public static int[] searchRange(int[] arr, int x) {
        int[] ans = new int[2];
        int n = arr.length;
        int low1 = 0, low2 = 0, high1 = n - 1, high2 = n - 1, idx1 = -1, idx2 = -1;
        while (low1 <= high1) {
            int mid = (low1 + high1) / 2;
            if (arr[mid] < x) low1 = mid + 1;
            else if (arr[mid] > x) high1 = mid - 1;
            else {
                idx1 = mid;
                high1 = mid - 1;
            }
        }
        ans[0] = idx1;
        while (low2 <= high2) {
            int mid = (low2 + high2) / 2;
            if (arr[mid] < x) low2 = mid + 1;
            else if (arr[mid] > x) high2 = mid - 1;
            else {
                idx2 = mid;
                low2 = mid + 1;
            }
        }
        ans[1] = idx2;
        return ans;
    }
    static void main(String[] args) {
        int []arr = {5,7,7,8,8,10};
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
         int x = 8;
         searchRange(arr,x);
        int[] ans = searchRange(arr, x);
       for(int ele : ans){
           System.out.print(ele+" ");
       }
    }
}
