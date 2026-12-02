package MultiDimensionalArrays_11;

import java.util.ArrayList;

public class Multiply2matrices_18 {
    static void main(String[] args) {
        int[][] a = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int[][] b = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        ArrayList<ArrayList<Integer>> ans = multiply(a, b);
        for (ArrayList<Integer> ele : ans) {
                System.out.print(ele + " ");
        }
    }

    public static ArrayList<ArrayList<Integer>> multiply(int[][] a, int[][] b) {
        int n = a.length;
        int[][] c = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    c[i][j] += (a[i][k] * b[k][j]);
                }
            }
        }
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ans.add(new ArrayList<>());
            for (int j = 0; j < n; j++) {
                ans.get(i).add(c[i][j]);
            }
        }
        return ans;
    }
}