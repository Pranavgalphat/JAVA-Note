package Strings_10;

public class GetMaxOccurChar_m1_17 {
    static void main(String[] args) {
        String s = "pranav";
        System.out.println("Max Occuring Char is "+getMaxOccuringChar(s));
    }
    public static char getMaxOccuringChar(String s) {
        // code here
        int n= s.length();
       int maxFreq = -1;
       char ans = s.charAt(0);
        for (int i = 0; i <n ; i++) {
            int Freq = 1;
           char ch = s.charAt(i);
            for (int j = i+1; j <n ; j++) {
                if(s.charAt(j)==ch) Freq++;
            }
            if(Freq>maxFreq){
                maxFreq=Freq;
                ans = ch;
            }else if (Freq==maxFreq && ch < ans){
                ans=ch;
            }
        }
        return ans;
    }
}
