package MultiDimensionalArrays_11;

public class RotateBy90Degree_11 {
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
        int [][] arr = {{2,8,3,4},{7,2,1,6},{5,5,4,1},{3,1,8,2}};
        print(arr);
        //transpose
        System.out.println("transpose");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        print(arr);
        // reverse Each Row
        System.out.println("reverse Each Row ");
        for (int i = 0; i < arr.length; i++) {
          int stCol = 0 ,endcol =arr[0].length -1;
          while(stCol<endcol){
              int temp = arr[i][stCol];
              arr[i][stCol] = arr[i][endcol];
              arr[i][endcol] = temp;
              stCol++;
              endcol--;
          }
        }
        print(arr);
    }
}
