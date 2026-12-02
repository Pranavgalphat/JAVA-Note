package ifelse;

import java.util.Scanner;

public class ternaryinvariable {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value : ");
        int n = sc.nextInt();

        int p = (n>=0) ? 100 : 0;
        System.out.println(p);
    }
}
