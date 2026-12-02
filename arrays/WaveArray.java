package arrays;

public class WaveArray {
    static void main(String[] args) {
        int[] arr = {2,4,7,8,9,10};
        for (int i = 0; i < arr.length; i += 2) {
            if (i== arr.length-1) break;

            int tem = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = tem;

        }
        for (int ele : arr) {
                System.out.print(ele + " ");
        }
    }
}
