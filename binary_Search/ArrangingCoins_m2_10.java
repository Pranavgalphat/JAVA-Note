package binary_Search;

import java.util.Scanner;

public class ArrangingCoins_m2_10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Arranging Coins\n" +
                "You have n coins and you want to build a staircase with these coins.\n" +
                " The staircase consists of k rows where the ith row has exactly i coins.\n" +
                " The last row of the staircase may be incomplete.\n" +
                "\n" +
                "Given the integer n, return the number of complete rows of the staircase you will build");
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        System.out.println( arranging(n));
    }

    static int arranging (int n) {
        long lo = 0,hi = n, ans = 0;
        while(lo<=hi){
            long mid = lo+(hi-lo)/2;
            long m = mid * (mid+1)/2;
            if(m==n) return (int)mid;
            else if (m>n){
                hi = mid -1;
            }
            else{
                ans = mid ;
                lo = mid +1;
            }
        }
        return (int)ans;
        }
    }