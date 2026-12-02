package MultiDimensionalArrays_11;

import java.util.ArrayList;

public class SnakePattern_6 {
    static void main(String[] args) {
      int matrix[][] = {{45, 48, 54},{21, 89, 87}, {70, 78, 15}};
        ArrayList<Integer> ans = snakePattern(matrix);

        System.out.println(ans);
    }
    public static ArrayList<Integer> snakePattern(int matrix[][]) {
        // code here
        int n = matrix.length;
        ArrayList<Integer>ans = new ArrayList<>();
        for(int i = 0 ; i < n ; i++){
            if(i%2==0){
                for(int j = 0 ; j < n ; j++){
                    ans.add(matrix[i][j]);
                }
            }else {
                for(int j = n-1 ; j >=0 ; j--){
                    ans.add(matrix[i][j]);
                }
            }
        }
        return ans;
    }
}
