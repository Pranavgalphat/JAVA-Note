package practice;

public class reverseOftheArrays {
    public static void main(){
        int []arr= {1,2,3,4,5,6,7,8,9};
        int n= arr.length;
        System.out.println("given array : ");
        for (int ele:arr){
            System.out.print(ele+" ");
        }
        System.out.println(" ");
        int i = 0, j =n-1;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        System.out.println("Reverse Of the array : ");
        for (int ele:arr){
            System.out.print(ele+" ");
        }
    }
}
