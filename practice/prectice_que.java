package practice;



public class prectice_que {
    public static void main (){
        int []arr = {1,3,4,60,98,12,6,40,2};
        int n = arr.length;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]>=max) max=arr[i];
        }
        System.out.println(max);
    }
}
