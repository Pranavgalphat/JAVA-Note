package basic_Sorting;

public class reverseBubbleSort_4 {
    public static void print (int []arr){
        for(int element : arr){
            System.out.print(element+" ");
        }
        System.out.println();
    }
    static void main(String[] args) {
        int [] arr = {1,7,8,5,4,26};
        print(arr);
        boolean isSorted = true;
        int n= arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j <n-1-i ; j++) {
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] =arr[j+1];
                    arr[j+1]=temp;
                    isSorted=false;
                }
            }
            if(isSorted==true)break;
        }
        print(arr);
    }
}
