package Recursion_12;

public class FunctionCallitSelf_1 {
    public static void main(String[]args){
        print(0);
    }
    static void print(int n) {
        if(n==5)return;
        System.out.println("pranav");
        print(n+1);
    }
}
