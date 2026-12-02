package Oops.Oops_basic;

//this is a demo to show initialisation of static variables
public class _12_StaticBlock {
    static int a = 4;
    static int b;

    // this only run onece ,when the first obj is create i.e when the class is loaded for the first time
    static {
        System.out.println("I am in static block");
        b = a*5;
    }

    static void main(String[] args) {
        _12_StaticBlock obj =new _12_StaticBlock();
        System.out.println(_12_StaticBlock.a+" "+ _12_StaticBlock.b);

        _12_StaticBlock.b+=3;
        System.out.println(_12_StaticBlock.a+" "+ _12_StaticBlock.b);

        _12_StaticBlock obj2 = new _12_StaticBlock();
        System.out.println(_12_StaticBlock.a+" "+ _12_StaticBlock.b);
    }
}
