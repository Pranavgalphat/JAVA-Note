package loop;

import java.util.Scanner;

public class printseries {
    public static void main (String[] args){
        System.out.println("print the ap 99 95 91 87 ......");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many term you print : ");
        int n = sc.nextInt();
        for (int i = 99; i >=n; i-=4) {
            System.out.println(i);

        }
    }
}
