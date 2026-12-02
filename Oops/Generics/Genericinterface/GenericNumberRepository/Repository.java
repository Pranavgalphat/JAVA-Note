package Oops.Generics.Genericinterface.GenericNumberRepository;

public interface Repository <T>{
    public void add(T value);
    T get();
    void update(T value);
}
