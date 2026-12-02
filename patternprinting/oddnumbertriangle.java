package patternprinting;

import java.util.Scanner;

public class oddnumbertriangle {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter any value : ");
        int n = sc.nextInt();
        int a =1;
        for (int i = 1; i <=n ; i++) {
            int tem = a;
            for (int j = 1; j <=i ; j++) {
                    System.out.print(tem+ " ");
                    tem+=2;
                }
            System.out.println();
            }
        }
    }