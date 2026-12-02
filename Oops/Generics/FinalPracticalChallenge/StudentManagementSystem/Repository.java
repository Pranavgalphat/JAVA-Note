package Oops.Generics.FinalPracticalChallenge.StudentManagementSystem;

public interface Repository<T>{
    void add(T value);
    T get(int index);
    void update(int index, T value);
    void display();
}
