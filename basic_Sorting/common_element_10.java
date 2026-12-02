package basic_Sorting;

import java.util.ArrayList;
import java.util.Arrays;

public class common_element_10 {
    static void main(String[] args) {
        int [] a ={9,2,3,7,1,2};
        int [] b ={1,6,4,8,2,9,10};
        ArrayList<Integer> ans = commonElements(a, b);
        System.out.println(ans);
    }
    public static ArrayList<Integer> commonElements(int a[], int b[]) {
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> ans = new ArrayList<>();
        int i = 0,j = 0;
        while(i<a.length && j<b.length){
            if(a[i]==b[j]) {
                ans.add(a[i]);
                i++;
                j++;
            }else if(a[i]<b[j])i++;
             else if(a[i]>b[j])j++;
        }
        return ans;
    }
}