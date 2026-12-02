package Oops.Generics.Genericinterface.InventorManagementSystem;

public interface Storage<T>{
   public void add(T item);
   T get();
    void update(T item);
}
