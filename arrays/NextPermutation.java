package arrays;

public class NextPermutation {
    static void main(String[] args) {
        int [] arr= {2,4,1,7,5,0};
        for (int element :arr){
            System.out.print(element+" ");
        }
        System.out.println();
        int n = arr.length;
        int i = n-2;
        while(i>=0 && arr[i]>=arr[i+1]){
            i--;
        }
        if(i>=0){
            int j = n-1;
        while (arr[j]<=arr[i]){
            j--;
        }
          swap(arr,i,j);
            for (int element :arr){
                System.out.print(element+" ");
            }
            System.out.println("swap");
        }
        reverse(arr,i+1,n-1);
       for (int element :arr){
           System.out.print(element+" ");
       }
    }
    static void swap(int [] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void reverse(int[]arr,int start,int end){
        while(start<end){
            swap(arr,start,end);
            start++;
            end--;
            for (int element :arr){
                System.out.print(element+" ");
            }
            System.out.println("rev");
        }
    }
}
