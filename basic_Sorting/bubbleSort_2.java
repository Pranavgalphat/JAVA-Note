package basic_Sorting;

public class bubbleSort_2 {
    static void print(int[] arr){
        for(int element: arr){
            System.out.print(element+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
     int []arr = {1,4,7,8,9,3,6};
     int n = arr.length;
     print(arr);
        for (int i = 0; i < n-1 ; i++) {
            for (int j = 0; j < n-1-i; j++) {
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        print(arr);
    }
}
