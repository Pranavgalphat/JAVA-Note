package Strings_10;

public class IsPalindrome_3 {
    static void main(String[] args) {
        String s ="AB  ba";
        s = s.toLowerCase();
        System.out.println(isPalindrome(s));
    }
   static boolean isPalindrome(String s) {
        // code here
        int i = 0 ,j = s.length()-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j)){
                i++;
                j--;
            }else {
                return false;
            }
        }
        return true;
    }
}
