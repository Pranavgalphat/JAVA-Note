package basic_java;

import org.w3c.dom.ls.LSOutput;

public class chardatatype  {
    public static void main(String[] args) {
        //typecasting - ek data typese doosra data type conversion
        char ch = 'A';
        int x = ch; // implicit typecasting
        System.out.println(x); // 65 because upper char is start form ASCII VALUE 65 for A



        char p ='a';
        int y = (int)p; //explicit typecasting
        System.out.println(y);//97 because lower char is start form  ASCII VALUE 97 for a


        char q = '3';
        int z =(int)q;
        System.out.println(z); //51 because number is start form ASCII VALUE 48 for 0

// integer to character
        int  x1 = 43 ;
        char a1 = (char)x1;
        System.out.println(a1); // +
    }
}
