package ifelse;

import java.util.Scanner;

public class profitandloss {
    public static void main(String[] args){
        System.out.println("find profit and loss");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the cost price : ");
        double cp = sc.nextDouble();
        System.out.print("Enter the selling price : ");
        double sp = sc.nextDouble();
        double p = sp-cp;
        double l = cp-sp;
        double pp = p*100/cp;
        double lp =l*100/cp;
        if(sp>cp){
            System.out.println("Profit is "+(p)+" and profit percentage is "+pp);
        } else if(sp==cp){
            System.out.println(" No Profit and No Loss ");
        }else{
            System.out.println("Loss is "+(l)+" loss percentage is "+lp);
        }
    }
}