package methods;

public class passbyvalue {
    public static void change(int n){
         n = 10;// this n is different
    }
    public static void main(String[] args){
        int n = 6;
        System.out.println(n);
        change(n);
        System.out.println(n);
    }
}
