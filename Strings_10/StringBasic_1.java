package Strings_10;

import java.util.Scanner;

public class StringBasic_1 {
    static void main(String[] args) {
        char [] arr = {'p','r','a','n','a','v'};
        String a ="pranav";
        String b = "galphat";
        for (char ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();

        String s = "HI My Name Is PRANAV GALPHAT";
        System.out.println(s);
        System.out.println();

          Scanner sc = new Scanner(System.in);
//        System.out.print("Enter any text msg :");
//        System.out.println();

        System.out.print("Enter any text msg : ");
        String p = sc.nextLine(); // nextline() is used for santence
        System.out.println(p);
        // concat
        a = a.concat(b);
        System.out.println(a);

         String c = "pawar";
         a = c+a;
        System.out.println(a);
    }
}