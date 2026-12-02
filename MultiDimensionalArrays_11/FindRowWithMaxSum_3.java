package MultiDimensionalArrays_11;

public class FindRowWithMaxSum_3 {
    static void main(String[] args) {
        int [][] arr = {{6,0,2,7,6},{1,3,7,2,2},{9,9,4,5,2}};
        int  MaxSum  = Integer.MIN_VALUE;
        int row =-1;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[0].length; j++) {
                sum+= arr[i][j];
            }
           if(sum>MaxSum){
               MaxSum=sum;
               row = i;
           }
        }
        System.out.println("ROW NO is "+row+" Max ans sum is "+MaxSum);
    }
}
