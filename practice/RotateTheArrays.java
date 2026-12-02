package practice;

public class RotateTheArrays {
    public static void main(){
        int [] arr = {1,2,3,4,5,6,7};
        int d = 3;
        int i =0,j= arr.length-1;
        rotate(arr,0,d-1);
        rotate(arr,d,j);
        rotate(arr,0,j);
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
    public static int rotate (int[]arr,int i,int j){
        while(i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr[i];
    }
}
