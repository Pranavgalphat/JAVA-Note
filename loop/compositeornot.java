package loop;

import java.util.Scanner;

public class compositeornot {
    static void main(String[] args) {
        System.out.println("check number composite or not ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n =sc.nextInt();
        boolean flag = true; // true means prime
        for (int i = 2; i <=Math.sqrt(n) ; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
        if(n==1) System.out.println("neither prime nor composite ");
        if (flag==false) System.out.println("composite number");
        if (flag == true) System.out.println("prime number");
        }
    }

