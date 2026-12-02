package loop;

import java.util.Scanner;

public class apm2 {
    static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.print("how many ap value do you want : ");
        int n = sc.nextInt();
        System.out.print(" Enter the first value of the ap : ");
        int a =sc.nextInt();
        System.out.print(" Enter the diffrent in ap : ");
        int d = sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            System.out.print(a+" ");
            a+=d;
        }
    }
}
