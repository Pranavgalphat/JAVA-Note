package Strings_10;

public class GetMaxOccurChar_m3_19 {
    static void main(String[] args) {
        String s = "pranav";
        System.out.println("Max Occuring Char is " + getMaxOccuringChar(s));
    }

    // by frequency Array method
    public static char getMaxOccuringChar(String s) {
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';// ya 97 bhi likh sakte hai
            freq[idx]++;
        }
        int maxFreq = 0 ;
        char ans = s.charAt(0);
        for (int i = 0; i < 26; i++) {
            if(freq[i]>maxFreq){
                maxFreq = freq[i];
                ans = (char)(i+97);
            }
        }
        return ans;
    }
}