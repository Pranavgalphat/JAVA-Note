package arrays;

public class ForEach {
    public static void main(String[] args){
        int [] arr = {5,8,2,6,9};
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        for (int ele :arr){
            ele *=2;
        }
        System.out.println();
    for (int ele : arr){
        System.out.print(ele +" ");// 2*ele is print because in which create an duplicate of array
    }
        for (int i = 0; i < arr.length ; i++) {
            arr[i]*=2;// in this array change is orignal array
        }
        System.out.println();
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
