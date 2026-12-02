package basic_Sorting;


public class arraySortOrNot_1 {
    static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        boolean issorted = true;
        for(int i =0;i<arr.length-1;i++){
            if(arr[i] > arr[i+1]){
                issorted = false;
                break;
            }
        }
        System.out.println(issorted);
    }
}
