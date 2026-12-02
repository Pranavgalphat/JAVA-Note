package basic_Sorting;

public class selection_rev_8 {
    static void print(int[]arr) {
       for(int element : arr) {
           System.out.print(element+" ");
       }
        System.out.println();
    }
    static void main(String[] args) {
        int [] arr = {1,5,3,6,8,-9,2};
        print(arr);
        int n = arr.length;
        for (int i = 0; i <n-1 ; i++) {
            int max =Integer.MIN_VALUE,maxidx=-1;
            for (int j = i; j < n; j++) {
                if(arr[j]>max){
                    max = arr[j];
                    maxidx =j;
                }
            }
            int temp = arr[i];
            arr[i]=arr[maxidx];
            arr[maxidx]=temp;
        }
        print(arr);
    }
}
