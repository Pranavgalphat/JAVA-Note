package Strings_10;

public class CountUniqueCharacters_12 {
    static void main(String[] args) {
       String s = "ABC";
       int ans =  uniqueLetterString(s);
        System.out.println(ans);
    }
    public static int uniqueLetterString(String s) {
        int n = s.length();
        int count =0;
        for( int i=0;i<n;i++) {
            for (int j=i; j<n; j++) {
                count += countUniqueChars(s, i, j);
            }
        }
        return count;
    }
    public static int countUniqueChars(String s, int l, int r) {
        int[] freq = new int[26];

        for (int i = l; i <= r; i++) {
            freq[s.charAt(i) - 'A']++;
        }

        int unique = 0;
        for (int f : freq) {
            if (f == 1) unique++;
        }
        return unique;
    }
}