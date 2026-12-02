package MultiDimensionalArrays_11;

public class ForEach {
    static void main(String[] args) {
        int [][] arr = {{6,0,2,7,6},{1,3,7,2,2},{9,9,4,5,2}};
        // by one foreach loop
//        for (int i = 0; i < arr.length ; i++) {
//            for(int ele : arr[i]){
//                System.out.print(ele+" ");
//            }
//            System.out.println();
//        }
        // by 2 foreach loop
        for(int [] a : arr){
            for (int ele : a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
