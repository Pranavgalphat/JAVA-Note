package practice;

public class missingNum {
    public static void main(){
        int [] arr = {1,3,4,5,6};
        int n = arr.length+1;
        int sum = 0;
        int s = n*(n+1)/2;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        System.out.println(s-sum);
    }
}
