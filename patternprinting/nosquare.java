package patternprinting;

import java.util.Scanner;

public class nosquare {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any value : ");
        int n = sc.nextInt();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=n ; j++) {
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}