package binary_Search;

import java.util.Scanner;

public class ArrangingCoins_m1_9 {
   static int sqrt (long n) {
        if(n==0) return 0;
        long lo = 1,hi = n;
        while (lo<=hi){
            long mid = lo+(hi-lo)/2;
            if(mid == n/mid) return (int)mid;
            else if (mid >n/mid) hi = mid-1;
            else lo = mid+1;
        }
        return (int)hi;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Arranging Coins\n" +

                "You have n coins and you want to build a staircase with these coins.\n" +
                " The staircase consists of k rows where the ith row has exactly i coins.\n" +
                " The last row of the staircase may be incomplete.\n" +
                "\n" +
                "Given the integer n, return the number of complete rows of the staircase you will build");
        System.out.println("Enter the number : ");
        int n = sc.nextInt(); // ex 8 then ans is 3 and n = 5 then ans is 2.
        long m =(long)n;
        //n= 1+2+3+...k
        // n=k*(k-1)/2
        //2n= k^2-k
        //k^2-k+2n=0
        //b-+sqrtroot b^2-4ac/2;
        // -1+(8k+1)/2
        int ans = sqrt(8*m+1);
        System.out.println((ans-1)/2);
    }
}
