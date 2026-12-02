package Strings_10;

public class CompareTo_6 {
   public static int CompareTo(String a, String b) {
       int n = Math.min(a.length(),b.length());
       for(int i = 0;i<n;i++){
           if (a.charAt(i) != b.charAt(i)) {
               return a.charAt(i) - b.charAt(i);
           }
       }
        return a.length()-b.length();
    }
    static void main(String[] args) {
        String a = "pranav";
        String b = "galphat";
        System.out.println(a.compareTo(b)); //direct method or built in method
        CompareTo(a,b);// by function
        int ans = CompareTo(a,b);
        System.out.println(ans);

    }
}
