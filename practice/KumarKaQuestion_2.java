package practice;

public class KumarKaQuestion_2 {
    // if a number is divisible by 3 than take two digit at a time
// from last and add it and check if the resultant is divisible by 3
// if not that number is divisible by 3 the take three number at a time
// and add it check if it even or odd

        public static void main(String[] args) {
            // Scanner sc = new Scanner(System.in);
            // System.out.print(" Enter the a number : ");
            int x = 345678;

            if (x % 3 == 0) {
                int y = x % 100;//78
                int x1 = x / 100;//3456
                int y1 = x1 % 100;//56
                int x2 = x1 / 100;//34
                int y2 = x2 % 100;//34

                int z = y + y1 + y2;
                if (z % 3 == 0) {
                    System.out.println("yas resultant is divisible by 3");
                } else {
                    System.out.println("no resultant is not divisible by 3");
                }
            } else {
                int a = x % 1000;//678
                int x1 = x / 1000;//345
                int a1 = x1 % 1000;//345
                int b = a + a1;
                if (b % 2 == 0) {
                    System.out.println(" nunber is even");
                } else {
                    System.out.println("number is odd");
                }
                System.out.println("no it is not divisible by 3");
            }
        }

    }