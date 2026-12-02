package Recursion_12;
//Given a number n, find the value of n raised to the power of its own reverse.
//Note: The result will always fit into a 32-bit signed integer.
public class PowerOfNumbersGfg_7 {
    static void main(String[] args) {
        int n = 2;
        int og = n;
        int rev = 0;
        while(n!=0){
            rev*=10;
            rev+=n%10;
            n/=10;
        }
        System.out.println(power(og,rev));
    }
    static int power(int n, int rev){
        if(rev==0)  return 1;
        return n*power(n,rev-1);
    }
}