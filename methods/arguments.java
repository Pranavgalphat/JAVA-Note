package methods;

public class arguments {
    public static void max(int a,int b,int c){ // parameters
        if(a>=b&&b>=c){
            System.out.println(a+" is an max number");
        } else if (b>=a && a>=c) {
            System.out.println(b+" is an max number");
        }else {
            System.out.println(c+" is an max number ");
        }
    }
            public static void main(String [] args){
                max(4,6,8);// arguments
            }
}
