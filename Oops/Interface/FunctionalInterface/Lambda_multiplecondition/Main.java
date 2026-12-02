package Oops.Interface.FunctionalInterface.Lambda_multiplecondition;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in );
        System.out.print("Enter leter  : ");
        String Leter = sc.nextLine();
        StringOperation upper = ( leter) -> leter.toUpperCase();

        StringOperation lower = ( leter) -> leter.toLowerCase();

        StringOperation  length  = ( leter) -> String.valueOf(leter.length());

        StringOperation reversed = (leter) -> {
            String result = "";
            // Loop backwards through the string
            for (int i = leter.length() - 1; i >= 0; i--) {
                result += leter.charAt(i);
            }
            return result;
        };

        System.out.println("Upper    : " + upper.operate(Leter));
        System.out.println("lower    : " + lower.operate(Leter));
        System.out.println("length   : " +length.operate(Leter));
        System.out.println("reversed : " + reversed.operate(Leter));
    }
}
