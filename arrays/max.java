package arrays;

public class max {
    static void main(String[] args) {
        int[] arr = {18,47,45,84,92,91};
        int n = arr.length;
        //int max = arr[0];
        int max =Integer.MIN_VALUE;
        for (int i = 0; i <n ; i++) {
         if (arr[i]>max) max=arr[i];
        }
        System.out.println(max);
    }
}