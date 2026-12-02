package Oops.Generics.FinalPracticalChallenge.LibraryManagementSystem;


import java.util.ArrayList;
import java.util.List;

import static Oops.Generics.FinalPracticalChallenge.StudentManagementSystem.StudentRepository.*;
import static Oops.Generics.FinalPracticalChallenge.StudentManagementSystem.StudentRepository.addMarks;
import static Oops.Generics.FinalPracticalChallenge.StudentManagementSystem.StudentRepository.displayList;

public class Main {
    public static void main(String[] args) {
        Library<Book> repository = new Library<>();
        Book b1 = new Book(101,"Grave of the Fireflies",25000.0);
        Book b2 = new Book(201,"Odyssey",25000.0);
        Book b3 = new Book(301,"Harry Potter",25000.0);
        repository.add(b1);
        repository.add(b2);
        repository.add(b3);
        repository.display();
        System.out.println(repository.get(1));
        Book update = new Book(401,"Harry Potter and the Chamber of Secrets",10000.0);
        repository.update(1,update);
        repository.display();
        List<Book> book  = new ArrayList<>();
        book.add(b1);
        book.add(b2);
        book.add(b3);
        Book result = findFirst(book,b1);
        System.out.println(result);
        List<Double> price = new ArrayList<>();
        price.add(8500.5);
        price.add(7800.0);
        price.add(9100.5);
        System.out.println("Calculate : "+calculateAverage(price));

        List<Double> doubleprice = new ArrayList<>();
        addMarks(doubleprice);
        List<Number> numberprice = new ArrayList<>();
        List<Object> objectprice = new ArrayList<>();

        addMarks(numberprice);
        addMarks(objectprice);
        displayList(book);
        displayList(doubleprice);
    }
}
