package loop;

import java.util.Scanner;

public class countdigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in );
        System.out.println("Enter any number : ");
        int n = sc.nextInt();
        if(n==0) n=1;// this line used for 0 is replaced by 1 or any
        // other no because this 0 is not count then
        // we 0 is replaced by any number to count
        int count = 0;
        while (n!=0){
            n/=10;
            count++;
        }
        System.out.println("Digits in this number is : "+count);
    }
}
