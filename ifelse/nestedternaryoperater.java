package ifelse;

import java.util.Scanner;

public class nestedternaryoperater {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the 1st number : ");
        int a = sc.nextInt();
        System.out.print("Enter the 2nd number : ");
        int b = sc.nextInt();
        System.out.print("Enter the 3rd number : ");
        int c = sc.nextInt();

        int p =((a>b)? ((a>c)? a:c): ((b>c)?b:c));
        System.out.println(p+" is a gretest number ");
    }
}
