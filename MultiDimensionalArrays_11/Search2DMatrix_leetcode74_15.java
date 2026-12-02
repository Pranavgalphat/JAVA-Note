package MultiDimensionalArrays_11;


public class Search2DMatrix_leetcode74_15 {
    static void main(String[] args) {
        int[][] arr = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int tar = 3;
        System.out.println(searchMatrix(arr, tar));
    }
    public static boolean searchMatrix(int[][] arr, int tar) {
         int row = arr.length, col = arr[0].length;
          int lo = 0 , hi = (row*row)-1;
          while (lo<=hi) {
              int mid = (lo + hi) / 2;
              int midRow = mid / col, midCol = mid % col;
              if (arr[midRow][midCol] == tar) return true;
              else if (arr[midRow][midCol] > tar) hi = mid - 1;
              else lo = mid + 1;
          }
        return false;
    }
}
