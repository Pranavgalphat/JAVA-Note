package arrays;
// this solution is called 2 pass technique.
public class Segregate0sAnd1s {
    static void print(int[] arr ,int numof0s,int n){
        for (int i = 0; i <numof0s; i++) {
            arr[i]=0;
        }
        for (int i = numof0s; i <n; i++) {
            arr[i]=1;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
    static void main(String[] args) {
        int [] arr ={0,0,0,1,0};
        int n = arr.length;
        int numof0s = 0;
        for (int ele : arr) {
            if (ele == 0) numof0s++;
        }
        print(arr,numof0s,n);
    }
}
