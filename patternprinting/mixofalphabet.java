package patternprinting;

import java.util.Scanner;

public class mixofalphabet {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value ");
        int n = sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            if (i%2!=0) {
                for (int j = 1; j <= n; j++) {
                    System.out.print((char) (i + 64)+" ");
                }
            } else {
                for (int j = 1; j <= n; j++) {
                    System.out.print((char) (i + 96)+" ");
                }
            }
            System.out.println();
        }
    }
}