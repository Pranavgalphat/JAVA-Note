package MultiDimensionalArrays_11;

import java.util.ArrayList;

public class SpiralOrder_17 {
    static void main(String[] args) {
      int [][] arr = {{1,2,3,4,5,6},{7,8,9,10,11,12},{13,14,15,16,17,18},{19,20,21,22,23,24},{25,26,27,28,29,30}};
        ArrayList<Integer> ans = spiralOrder(arr);
        for(int ele : ans){
            System.out.print(ele+" ");
        }
      }
      public static ArrayList<Integer> spiralOrder (int [][]arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int m = arr.length,n = arr[0].length;
        int FirstRow = 0,LastRow = m-1, FirstCol = 0,LastCol = n-1;
        int TotalNoOfEle = m*n ;
    while (ans.size()<TotalNoOfEle){
        for (int j= FirstCol; j <=LastCol; j++) {
            ans.add(arr[FirstRow][j]);
        }
        FirstRow++;
        if(ans.size()==TotalNoOfEle) break;
        for (int i= FirstRow; i <=LastRow; i++)
            ans.add(arr[i][LastCol]);
        LastCol--;
        if(ans.size()==TotalNoOfEle) break;
        for (int j= LastCol; j>=FirstCol;j--)
            ans.add(arr[LastRow][j]);
        LastRow--;
        if(ans.size()==TotalNoOfEle)break;
        for (int i= LastRow; i>=FirstRow ; i--)
            ans.add(arr[i][FirstCol]);
        FirstCol++;
    }
        return ans;
    }
}
