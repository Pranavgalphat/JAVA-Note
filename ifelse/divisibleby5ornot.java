package ifelse;

import java.util.Scanner;

public class divisibleby5ornot {
    public static void main(String[] args){
        System.out.println("checking the number divisible are not ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number ");
        int n =sc.nextInt();
        if(n%5==0){
            System.out.println(n+" is divisible by 5");
        }else {
            System.out.println(n+" is not divisible by 5");
        }
    }
}