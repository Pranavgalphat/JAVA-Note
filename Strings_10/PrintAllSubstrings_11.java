package Strings_10;

public class PrintAllSubstrings_11 {
    static void main(String[] args) {
        String s = "PRANAV";
        int n = s.length();
       for( int i=0;i<n;i++) {
           for (int j=i; j<n; j++) {
               System.out.print(s.substring(i,j+1)+" ");
           }
           System.out.println();
       }
    }
}