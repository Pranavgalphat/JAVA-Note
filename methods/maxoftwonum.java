package methods;

import java.util.Scanner;

    public class maxoftwonum {
        public static int max(int a,int b,int c){
         if(a>=b&&a>=c) return a;
         else if (b>=a&&b>=c) return b;
         else return c;
        }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number :");
        int a = sc.nextInt();
        System.out.print("Enter the second number : ");
        int b = sc.nextInt();
        System.out.print("Enter the third number : ");
        int c = sc.nextInt();
        System.out.println(max(a,b,c)+" is the max number ");
    }
}
