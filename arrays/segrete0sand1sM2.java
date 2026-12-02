package arrays;

public class segrete0sand1sM2 {
    static void main(String[] args) {
        int [] arr ={1,0,1,0,1,};
        int n = arr.length;
        int i =0,j=n-1;
        while (i<j){
            if(arr[i]==0) i++;
            else if (arr[j]==1) j--;
            else if (arr[i]==1 && arr[j]==0) {
                int tem =arr[i];
                arr[i]=arr[j];
                arr[j]=tem;
                i++;
                j--;
            }
        }
        for (int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
