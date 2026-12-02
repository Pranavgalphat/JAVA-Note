package arrays;

import java.util.ArrayList;

import java.util.Collections;

public class ArrayListsInBasic {
    static void main(String[] args) {
        ArrayList<Integer> arr =new ArrayList<>();// ArrayList created
        arr.add(25);
        arr.add(21);
        arr.add(18);
        arr.add(5);
        arr.add(10);

        System.out.println("array 3 element "+arr.get(3));
        //arr[3] arraylist me syntex nhi chalta
        arr.set(3,50);// this is used for change the element of the arraylist


        //method of printing in arraylist

        System.out.println(arr);// this type of is not used of swap
        // because not traversing the array by ourselves

        int n =arr.size();
        for (int i = 0; i <n ; i++) {
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();

        for (int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();

        // reverse the array by build in
        //Collections.reverse(arr);

        int i =0,j= arr.size()-1;
        while (i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.print(arr);

        ArrayList<Character> array = new ArrayList<>();

    }
}
