package MultiDimensionalArrays_11;

public class TransposeOfMatrix_forAll_9 {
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
        int [][] arr = {{2,8,3,4,7},{7,2,1,6,3},{5,5,4,1,4},{3,1,8,2,6}};
        print(arr);
        int row = arr.length;
        int col = arr[0].length;
        int [][] ans = new int[col][row];
        for(int i = 0 ; i < col; i++){
            for (int j = 0; j < row; j++) {
                ans[i][j] = arr[j][i];
            }
        }
        print(ans);
    }
}
