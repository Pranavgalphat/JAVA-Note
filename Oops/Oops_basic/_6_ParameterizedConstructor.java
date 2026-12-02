package Oops.Oops_basic;

public class _6_ParameterizedConstructor {
    public static  class Empolyee{
        String name;
        int id;
        int salary;
        Empolyee(String name ,int id,int salary){
            this.name =name;
            this.id =id;
            this.salary=salary;
        }
        void display() {
            System.out.println("Name   : " + name);
            System.out.println("id     : " + id);
            System.out.println("Salary : " + salary);
        }
    }
   public static void main(String[] args) {
        Empolyee emp1=new Empolyee("Pranav Galphat",166,500000);
        Empolyee emp2=new Empolyee("piyush pawar",163,50000);
        Empolyee emp3=new Empolyee("Kunika Bopche",128,150000);
        emp1.display();
        System.out.println("__________________________");
        emp2.display();
        System.out.println("__________________________");
        emp3.display();
    }
}