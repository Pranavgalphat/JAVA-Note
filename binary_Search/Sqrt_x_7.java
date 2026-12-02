package binary_Search;

import java.util.Scanner;

public class Sqrt_x_7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System. in);
        System.out.print("Enter the square root : ");
       int x = sc.nextInt();
        System.out.println();
       mySqrt(x);
       int hi = mySqrt(x);
        System.out.println("the square root of "+x+" rounded down to the nearest integer is "+hi);
    }
    public static int mySqrt(int x) {
        if(x==0) return 0;// 0*0 = 0;
        int lo = 1, hi = x;
        while(lo<=hi){
            int mid = lo+(hi-lo)/2; // another method of mid
            if (mid == x/mid) return mid;
            else if (mid>x/mid) hi= mid -1;//mid*mid >x
            else  lo = mid+1;
        }
        return hi;
    }
}
