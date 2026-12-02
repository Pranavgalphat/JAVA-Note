package ifelse;

import java.util.Scanner;

public class Studentcode {
    static void main(String[] args) {
        System.out.print("Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a%3==0 && a%5==0){
            System.out.println(" carryminati ");
        } else if (a%3==0) {
            System.out.println("bhuvan bam");
        } else if (a%5==0) {
            System.out.println("ashish chanchlani");
        }else{
            System.out.println("harsh baniwal");
    }
}
}