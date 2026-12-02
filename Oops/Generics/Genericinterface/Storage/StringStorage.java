package Oops.Generics.Genericinterface.Storage;


public class StringStorage implements Storage<String> {
    private String value;

    StringStorage(String value){
        this.value=value;
    }

    public static void main(String[] args) {
        Storage<String> a  =  new StringStorage("Pranav ");
        Storage<String> b  =  new StringStorage("Galphat");
        a.add("pranav");
        System.out.println(a.get());
    }


    @Override
    public void add(String value) {
        this.value = value;
    }

    @Override
    public String get() {
        return  value ;
    }

    @Override
    public void update(String item) {

    }
}
