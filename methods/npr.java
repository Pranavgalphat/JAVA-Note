package methods;

import java.util.Scanner;

public class npr {
    public static int fact(int n){
       int fact = 1;
        for (int i = 1; i <=n ; i++) {
            fact*=i;
        }
        return fact;
    }

    static void main(String[] args) {
        Scanner sc =new Scanner(System .in);
        System.out.print("Enter value of n : ");
        int n = sc.nextInt();
        System.out.print("Enter the value of r : ");
        int r = sc.nextInt();
       int npr =fact(n)/fact(n-r);
        System.out.println(npr+" is NPR of n is equal to "+n+" and r is equal to "+r);
    }
}
