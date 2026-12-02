package Oops.Generics.Genericinterface.Storage;

public interface Storage <T>{
    void add(T value);
    T get();

    void update(T item);
}
