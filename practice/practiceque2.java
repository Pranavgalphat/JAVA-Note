package practice;

public class practiceque2 {
    public static void main(){
        int [] arr = {10,20,30,40,50,60};
        for (int i = 0; i < arr.length; i++) {
            if(i%2==0){
                 System.out.println(arr[i]+10);
            }else System.out.println(arr[i]*2);
        }
    }
}
