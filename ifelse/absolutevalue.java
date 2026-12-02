package ifelse;

import java.util.Scanner;

public class absolutevalue {
    static void main(String[] args) {
        System.out.println("print the absolute value of that integer" );
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value ");
        int n =sc.nextInt();

        if(n>=0){
            System.out.println(n+" is absoelute value ");
        }else {
            System.out.println(-n+" is absoelute value ");
        }

    }
}
