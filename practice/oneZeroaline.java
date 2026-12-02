package practice;

public class oneZeroaline {
    public static void main() {
        int[] arr = {1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 0};
        int n = arr.length;
        int i = 0, j = n-1;
            one(arr, i, j);

    }

    private static void one(int[] arr, int i, int j) {
        while (i < j) {
            if (arr[i] == 0) i++;
            else if (arr[j] == 1) j--;
            else {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }
}
