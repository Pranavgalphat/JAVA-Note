package arrays;
//muliply odd indexed element by 2 and add 10 to even indexed elements
public class OddEvenMultiplyAndAdd {
    static void main(String[] args) {
        int[] arr ={10,20,30,40,50,60};
        System.out.println("muliply odd indexed element by 2 and add 10 to even indexed elements");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        int n = arr.length;
        for (int i = 0; i <n ; i++) {
            if(i%2==0){
                System.out.print(arr[i]+10+" ");
            }
            else if (i==0) {
                System.out.print(arr[i]+10+" ");
            }
            else {
                System.out.print(arr[i]*2+" ");
            }
        }
    }
}
