package ifelse;

import java.util.Scanner;

public class sideofatriangle {
    static void main(String[] args) {
        System.out.println("check the side of a triangle ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st side ");
        int a= sc.nextInt();
        System.out.print("Enter 2nd side ");
        int b = sc.nextInt();
        System.out.print("Enter 3rd side ");
        int c = sc.nextInt();

        if(a+b>c && b+c>a && c+a>b){
            System.out.println("Valid Triangle ");
        }else {
            System.out.println("Invalid Triangle ");
        }
    }
}
