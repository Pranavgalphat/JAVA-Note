package ifelse;

import java.util.Scanner;

public class integerornot {
    public static void main(String[] args){
        System.out.println("check the number is integer are not");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number ");
        double n = sc.nextDouble();
        int x = (int)n;
        if(n-x==0){
            System.out.println(n+" is an integer ");
        }else {
            System.out.println(n+" is not an integer ");
        }
    }
}
