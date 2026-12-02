package methods;

import java.util.Scanner;

public class factorial {
    public static int fact(int a){
        int fact =1;
        for (int i = 1; i<=a; i++) {
            fact*=i;
        }
        return fact;
    }

    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        System.out.println(fact(n)+" is the factorial of "+n);
    }
}
