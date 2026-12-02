package Oops.Generics;

public class MultipleTypePara<K,V>{
    K key;
    V value;

    public void setKey(K key) {
        this.key = key;
    }

    public  void setValue(V value) {
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    public static <K, V> void printPair(K key, V value){
        System.out.println("key   : "+key);
        System.out.println("value : "+value);
    }

    public static void main(String[] args) {
        MultipleTypePara<Integer, String> multipleTypePara1 = new MultipleTypePara<>();
        MultipleTypePara<String,Double> multipleTypePara2 = new MultipleTypePara<>();
        MultipleTypePara<String, Boolean> multipleTypePara3 = new MultipleTypePara<>();
        Integer Id = 101;
        String name = "pranav";
        String salary = "Salary";
        Double money = 50000.0;
        String pass = "Passed";
        Boolean True = true;
        multipleTypePara1.setKey(Id);
        multipleTypePara1.setValue(name);
        multipleTypePara2.setKey(salary);
        multipleTypePara2.setValue(money);
        multipleTypePara3.setKey(pass);
        multipleTypePara3.setValue(True);
        System.out.println("ID    : "+ multipleTypePara1.getKey());
        System.out.println("Name  : "+multipleTypePara1.getValue());
        System.out.println();
        System.out.println("Key   : "+multipleTypePara2.getKey());
        System.out.println("Value : "+multipleTypePara2.getValue());
        System.out.println();
        System.out.println("Key   : "+multipleTypePara3.getKey());
        System.out.println("Value : "+multipleTypePara3.getValue());
        System.out.println("------Two perameter-----");
        MultipleTypePara.printPair(Id,name);
        MultipleTypePara.printPair(salary,money);
        MultipleTypePara.printPair(pass,True);
    }
}
