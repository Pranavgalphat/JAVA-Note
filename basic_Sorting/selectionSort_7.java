package basic_Sorting;

public class selectionSort_7 {
    static void print(int []arr) {
      for(int element : arr) {
          System.out.print(element+" ");
      }
        System.out.println();
    }
    static void main(String[] args) {
        int []arr={1,5,3,7,9,2,-5,2};
        print(arr);
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            int min = Integer.MAX_VALUE,mindx =-1;
            for (int j = i; j <n; j++) {
                if(arr[j]<min){
                min = arr[j];
                mindx = j;
                }
            }
            int temp =arr[i];
            arr[i] = arr[mindx];
           arr[mindx] = temp;
        }
        print(arr);
    }
}

