package ifelse;

import java.util.Scanner;

public class magnitude {
    public static void main(String[] args){
        System.out.println(" magnitude is smaller then 69 or not ");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number : ");
         double n = sc.nextDouble();
         if(n>-69 && n<69){
             System.out.println("smaller then 69");
         } else {
             System.out.println("not smaller then 69");
         }
    }
}
