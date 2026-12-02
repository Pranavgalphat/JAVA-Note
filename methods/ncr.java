package methods;

import java.util.Scanner;

public class ncr {
    public static int fact(int n ){
        int fact =1;
        for (int i = 1; i<=n; i++) {
            fact*=i;
        }
        return fact;
    }

    static void main(String[] args) {
        Scanner sc =new Scanner(System.in) ;
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.print("Enter r : ");
        int r = sc.nextInt();
        int ncr = fact(n)/(fact(r)*fact(n-r));
        System.out.println(ncr+" is the ncr for n is "+n+" and r is "+r);
    }
}
