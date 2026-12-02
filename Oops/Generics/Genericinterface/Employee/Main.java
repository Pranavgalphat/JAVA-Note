package Oops.Generics.Genericinterface.Employee;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Name      : ");
        String name1 = sc.nextLine();

        System.out.print("ProductId : ");
        int productId=sc.nextInt();

        System.out.print("Price     : ");
        double price = sc.nextDouble();
        sc.nextLine();

        Product p1 = new  Product(name1,productId,price);
        Product p2 = new Product(name1,productId,100000);
        Repository<Product> repository = new ProductRepository();
        repository.save(p1);

        System.out.println("\nBefore Update:\n");
        System.out.println(repository.get());

        repository.updata(p2);
        System.out.println("\nAfter Update : \n");
        System.out.println(repository.get());

        System.out.print("Name   : ");
        String name2 = sc.nextLine();
        System.out.print("ID     : ");
        int id=sc.nextInt();
        System.out.print("Salary : ");
        double salary = sc.nextDouble();

        Employee E1 = new Employee(name2,id,salary);
        Employee E2 = new Employee(name2,id,100000);
        Repository<Employee> repository2 = new EmployeeRepository();

        repository2.save(E1);
        System.out.println("\nBefore Update : \n");
        System.out.println(repository.get());

        repository2.updata(E2);
        System.out.println("\nAfter Update : \n");
        System.out.println(repository.get());

    }
}
