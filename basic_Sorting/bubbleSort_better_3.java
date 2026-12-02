package basic_Sorting;

public class bubbleSort_better_3 {
    public static void print(int[] arr){
        for(int element : arr){
            System.out.print(element);
        }
        System.out.println();
    }
    static void main(String[] args) {
        int [] arr = {1,9,7,6,4,2,5};
        print(arr);
        int n =arr.length;
        boolean isSorted = true;
        for(int i=0;i<n-1;i++){
            for(int j = 0; j <n-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    isSorted =false;
                }
            }
            if(isSorted==true) break;
        }
        print(arr);
    }
}
