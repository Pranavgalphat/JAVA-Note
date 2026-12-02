package Oops.Generics.Genericinterface.Storage;


public class IntegerStorage implements Storage<Integer> {
    private Integer value;

    IntegerStorage(Integer value){
        this.value=value;
    }
    public static void main(String[] args) {
        Storage<Integer> a = new IntegerStorage(10);
        Storage<Integer> b = new IntegerStorage(10);
        a.add(100);
        System.out.println(a.get());
    }

    @Override
    public void add(Integer value) {
        this.value = value;
    }

    @Override
    public Integer get() {
        return value;
    }

    @Override
    public void update(Integer item) {

    }
}
