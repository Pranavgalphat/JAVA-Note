package arrays;

public class PushZeroToEnd {
    static void main(String[] args) {
        int[] arr = {1,2,0,4,3,0,5,0};
        int n = arr.length;
        int i =0,j=n-1;
        while (i<j) {
            if (arr[j] == 0) j--;
            else if (arr[i] != 0) i++;
            else if (arr[i] == 0 && arr[j] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
