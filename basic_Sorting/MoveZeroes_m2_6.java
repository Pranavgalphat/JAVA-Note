package basic_Sorting;

public class MoveZeroes_m2_6 {
    static void main(String[] args) {
        int[] arr = {1, 0, 7, 8, 0, 3, 0, 2, 1};
        int n = arr.length;
        int j = 0;
        for (int i = 0; i < n; i++) {
            if(arr[i]!=0){
                if(i!=j){
                    int temp = arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
                j++;
            }
        }
        for(int element: arr){
            System.out.print(element+" ");
        }
    }
}
