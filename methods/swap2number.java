package methods;

import java.util.Scanner;

public class swap2number {
    public static void swap(int a, int b) {
        int temp = 1;
        temp =a;
        a = b;
        b = temp;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
         int b =sc.nextInt();
        System.out.println(a+" "+ b);
        swap(a,b);
        System.out.println(a+" "+b);
    }
}
