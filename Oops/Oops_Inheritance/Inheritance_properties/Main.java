package Oops.Oops_Inheritance.Inheritance_properties;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length :");
        double length = sc.nextDouble();
        System.out.print("Enter width  :");
        double width = sc.nextDouble();
        System.out.print("Enter height  :");
        double height = sc.nextDouble();

        Box box = new Box();
        box.display();
        Box box2 = new Box(length);
        box2.display();

        Box box3 = new Box(length,width,height);
        box3.display();

        Box box4 = new Box(box3);
        box4.display();


        boxweight box5 =new boxweight();
        System.out.println(box5.height+" "+ box5.weight+" "+ box5.length + box5.weight);

        // inheritence

        boxweight box6 =new boxweight(2,3,3, 5);
        System.out.println(box6.length+" "+box6.width+" "+box6.height+" "+box6.weight);

        Box box7= new boxweight(); //Child object can be stored in Parent reference. this is called upcasting
        System.out.println(box7.height+" "+ box7.width+" "+ box7.length);

//        boxweight box8 = new Box(); // A parent object cannot be stored directly in a child reference. this is called downcast
//        System.out.println(box8.height+" "+ box8.width+" "+ box8.length);

        boxweight box9 = new boxweight(10,20,30,40);
       boxweight box10 = new boxweight(box9);
        System.out.println(box10.length+" length "+box10.weight+" weight");
    }
}
