package Oops.Generics;



public class WildcardvsTypeParameter <T>{
    T value;
    WildcardvsTypeParameter(T value){
        this.value= value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static <T extends Number> T getFirst(T a, T b){
       return a;
    }
    public static <T extends Number> double multiply(T a, T b){
        return a.doubleValue()*b.doubleValue();
    }
    public static double sum(WildcardvsTypeParameter<? extends Number> a,
                             WildcardvsTypeParameter<? extends Number> b){
       return a.getValue().doubleValue()+b.getValue().doubleValue();
    }

   public static void main(String[] args) {
       WildcardvsTypeParameter<Integer> a  = new WildcardvsTypeParameter<>(10);
       WildcardvsTypeParameter<Double> b  = new WildcardvsTypeParameter<>(10.10);
       WildcardvsTypeParameter<Float> c  = new WildcardvsTypeParameter<>(10.2f);

       System.out.println(getFirst(a.value,b.value));
       System.out.println(sum(a,b));
       System.out.println(multiply(a.value, b.value));
   }
}
