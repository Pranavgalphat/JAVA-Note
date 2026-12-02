package MultiDimensionalArrays_11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PascalTriangleII_leetcode_119_14 {
    static void main(String[] args) {
        int n = 3;
        List<List<Integer>> ans = generate(n);
        for (int i = 0; i < ans.size(); i++) {
            for (int j = 0; j <ans.get(i).size() ; j++) {
                System.out.print(ans.get(i).get(j)+" ");
            }
            System.out.println();
        }
    }
    public static List<List<Integer>> generate(int rowIndex) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = rowIndex+1;
        for (int i = 0; i < n; i++) {
            List<Integer> list = new ArrayList<>();
            for (int j = 0; j <=i ; j++) {
                list.add(1);
            }
            ans.add(list);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <=i; j++) {
               if(j==0||j==i) ans.get(i).set(j,1);
               else {
                   int val = ans.get(i-1).get(j)+ans.get(i-1).get(j-1);
                   ans.get(i).set(j,val);
               }
            }
        }
        return Collections.singletonList(ans.get(rowIndex));
    }
}