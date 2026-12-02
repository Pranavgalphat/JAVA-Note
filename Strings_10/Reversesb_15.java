package Strings_10;

public class Reversesb_15 {
    static void main(String[] args) {
        String  s =  "Pranav";
        StringBuilder sb = new StringBuilder(s);
      //  sb.reverse(); builtIn method
        int i = 0 , j = sb.length()-1;
        while(i<=j){
            char temp1 = sb.charAt(i);
             char temp2 = sb.charAt(j);
             sb.setCharAt(i,temp2);
             sb.setCharAt(j,temp1);
             i++;
             j--;
        }
        System.out.println(sb);

        // delete and Insert in StringBuilder
        System.out.println("delete and Insert in StringBuilder");
        String p = "Galphat";
        StringBuilder Sb = new StringBuilder(p);
        Sb.deleteCharAt(1);// delete one leter
        System.out.println(Sb);
        Sb.delete(3,6); //delete start to end
        System.out.println(Sb);
        Sb.insert(1,"a");
        System.out.println(Sb);

        // reverse by stringBuilder
        System.out.println(" reverse by stringBuilder");
        String a = "power";
        StringBuilder pk = new StringBuilder(a);
        pk.reverse();
        a= sb.toString();
        System.out.println(a);
    }
}