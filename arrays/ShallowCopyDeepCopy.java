package arrays;


import java.util.Arrays;

public class ShallowCopyDeepCopy {
    static void main(String[] args) {
        int a=4;// 4 bites leta hai ye
        int[] arr ={10,20,30,40};//16 byte
//        int [] x =arr;// x is shallow copy of arr
//        x[0]=100;
//        System.out.println(arr[0]);
        int[] deep = Arrays.copyOf(arr,arr.length);
        deep[0]=100;
        System.out.println(arr[0]);
        System.out.println(deep[0]);
    }
}
