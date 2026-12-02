package Strings_10;

public class InterningNew_13 {
    public static boolean equals(String S1,String S2){
        if(S1.length()!=S2.length())  return false;
        for(int i = 0 ; i < S1.length(); i++){
            if(S1.charAt(i)!=S2.charAt(i)) return false;
        }
        return true;
    }
    static void main(String[] args) {
//        String S1 = new String("pranav");
//        String S2 = new String("pranav");
//        System.out.println(S1==S2); //false
//

        String S1 = ("pranav");
        String S2 = ("pranav");

        System.out.println(S1.equals(S2)); //true
        boolean ans = equals(S1,S2);
        System.out.println(ans);
    }
}
