package methods;

public class returnismandatory {
    public static int p(int a){
       if(a<5){
           return a;
       }else{
             return -3;
       }
    }
    public static void main(String []args){
        System.out.println(p(3));
    }
}