package arrays;

public class reversePartOfArray {
    static void main(String[] args) {
        int [] arr = {3,19,56,9,83,18,24,85,14};
        int n = arr.length;
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
        int i =3,j=5;//reverse the part of arrays :
        while (i<j){
            int tem = arr[i];
            arr[i] = arr[j];
            arr[j] = tem;
            i++;
            j--;
        }
       for(int ele : arr){
           System.out.print(ele+" ");
       }
    }
}
