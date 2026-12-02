package MultiDimensionalArrays_11;

import java.util.Scanner;

public class OutputIn2DArray_1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [][] arr = new int[3][4];
        //int [][] arr = {{6,0,2,7,6},{1,3,7,2,2},{1,3,7,2,2},{9,9,4,5,2}};
        System.out.println("Enter the Element : ");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
              arr [i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
