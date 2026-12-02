package arrays;

public class ReverseArray {
    static void main(String[] args) {
        int [] arr = {3,19,56,9,83,18,24,85,14};
        int n = arr.length;
        for (int i = 0; i < n ; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
//        for (int i = 0; i <n/2 ; i++) {
//            //swap arr[i] and arr[n-1-i]
//            int tem =arr[i];
//            arr[i] =arr[n-1-i];
//            arr[n-1-i] =tem;
//        }

        int i=0,j=n-1;
        while (i<j){
            int tem = arr[i];
            arr[i]=arr[j];
            arr[j]= tem;
            i++;
            j--;
        }
//        for(int a =0;a<n;a++)
//        System.out.print(arr[a]+" ");
        for(int ele: arr){
            System.out.print(ele+" ");
        }
    }
}
