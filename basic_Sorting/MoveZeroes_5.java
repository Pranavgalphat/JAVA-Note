package basic_Sorting;

public class MoveZeroes_5 {
    static void main(String[] args) {
         int [] arr ={1,0,6,3,0,5,8,0};
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }
        while (count < n) {
            arr[count] = 0;
            count++;
        }
       for(int element : arr){
           System.out.print(element+" ");
       }
    }
}