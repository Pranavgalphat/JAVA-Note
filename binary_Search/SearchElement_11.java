package binary_Search;

public class SearchElement_11 {
    static void main(String[] args) {
        int[]array = {5,6,7,8,9,10,1,2,3};
        int target = 10;
        int ans = Search(array,target);
        System.out.println(ans);
    }
    static int Search(int array[], int target) {
        int lo = 0 , hi = array.length-1;
        while(lo<=hi){
            int mid = lo + (hi-lo)/2;
            if(array[mid] == target) return mid;
            else if (array[lo]<=array[mid]) {//lo to mid is sorted
                if (array[lo]<=target && target<array[mid]) hi = mid - 1;
                else lo = mid + 1;
            }
            else{ // mid to high is sorted
                if(array[mid]<target && target <= array[hi]) lo = mid + 1;
                else hi = mid -1;
            }
        }
        return -1;
    }
}