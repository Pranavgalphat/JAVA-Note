package Oops.Generics.Genericinterface.Employee;

public interface Repository<T> {
    void save(T data);
    T get();
    void updata(T data);
}
