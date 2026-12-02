package ifelse;

import java.util.Scanner;

//"take positive integer input and tell if ti is odd even"
public class oddandeven {
    public static void main (String[] args){
        System.out.println("take positive integer input and tell if ti is odd even");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number : ");
        int n = sc.nextInt();
        if (n%2==0){
            System.out.println(n+" is an Even Number");
        }else
        {
            System.out.println(n+" is an Odd Number :");
        }
    }
}
