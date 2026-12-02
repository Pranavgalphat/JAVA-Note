package MultiDimensionalArrays_11;

public class RotateBy90Degree_mySolve10 {
    public static void print (int[][]arr){
        for (int[] a : arr){
            for( int ele  : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    static void main(String[] args) {
        // it takes extra space
        int [][] arr = {{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,2}};
        print(arr);
        int n = arr.length;
        int m =arr[0].length;
        for (int j = 0; j <n ; j++) {
            for (int i = m-1; i>=0; i--) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
