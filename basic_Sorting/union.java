package basic_Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class union {

    static void main(String[] args) {
        int[] a = {9, 2, 3, 7, 1, 2};
        int[] b = {1, 6, 4, 8, 2, 9, 10};
        Arrays.sort(a);
        Arrays.sort(b);
        ArrayList<Integer> ans = new ArrayList<>();
        int i = 0,j = 0;
        while(i<a.length && j<b.length){

            //this is used to skiping because some element in array are also repeated

            if (i > 0 && a[i] == a[i - 1]) {
                i++;
                continue;

            }
            if (j > 0 && b[j] == b[j - 1]) {
                j++;
                continue;
            }


            if(a[i]<b[j]) {
                ans.add(a[i]);
                i++;
            }
            else if(a[i]>b[j]){ ans.add(b[j]);
                j++;

            }else {
                ans.add(a[i]);
                i++;
                j++;
            }

        }

        while(i<a.length){
            if(i==0 || a[i]!=a[i-1])
                ans.add(a[i]);
            i++;
        }
        while(j<b.length){
            if (j==0 || b[j]!=b[j-1] ) ans.add(b[j]);
            j++;
        }
        System.out.println(ans);
    }
}
