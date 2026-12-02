package Oops.Generics.FinalPracticalChallenge.LibraryManagementSystem;

public interface Repository <T>{
    void add(T item);
    T get(int index);
    void update(int index, T item);
    void display();
}
