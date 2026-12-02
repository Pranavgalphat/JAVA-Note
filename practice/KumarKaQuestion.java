package practice;

import java.util.Scanner;

public class KumarKaQuestion {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int resultant = 0;
        if(n%3==0){
            int last=n%10;
             n/=10;
             int secondlast =n%10;
             resultant = last+secondlast;
            System.out.println("resultant of last two digit is "+resultant);
        }else {
            int last = n % 10;
            n /= 10;
            int secondlast = n % 10;
            n /= 10;
            int thirdlast = n % 10;
             resultant = last + secondlast + thirdlast;
            System.out.println("resultant of last three digit is "+resultant);
        }
        if (resultant%2==0){
            System.out.println("resultant is "+resultant+" is an Even Number");
        }else
        {
            System.out.println("resultant is "+resultant+" is an Odd Number :");
        }
    }
}