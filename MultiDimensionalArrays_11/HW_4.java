package MultiDimensionalArrays_11;

public class HW_4 {
    static void main(String[] args) {
     // Find the minimum element out of all the maximum elements of each row
        int [][] arr = {{2,8,3,4,7},{7,2,1,6,3},{5,5,4,1,4},{3,1,8,2,6}};
        int minofRowMax =Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int rowmax = Integer.MIN_VALUE;
            for (int j = 0; j < arr[0].length; j++) {
                if (rowmax < arr[i][j]) rowmax = arr[i][j];
            }
            if (rowmax < minofRowMax) minofRowMax = rowmax;
        }
        System.out.println("Minimum of row maximums: " + minofRowMax);
    }
}
