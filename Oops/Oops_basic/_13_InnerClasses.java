package Oops.Oops_basic;

// class Test{ // outside the class
//    String name ;
//    public Test (String name){
//        this.name =name;
//    }
//}

public class _13_InnerClasses {

    static class Test{
        String name ;
        public Test (String name){
            this.name =name;
        }
    }

    public static void main(String[] args) {
        Test a = new Test("piyush");
        Test b = new Test("pranav");

        System.out.println(a.name);
        System.out.println(b.name);
    }
}
