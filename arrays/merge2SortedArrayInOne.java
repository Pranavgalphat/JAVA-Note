package arrays;

public class merge2SortedArrayInOne {
    static void main(String[] args) {
        int [] a ={2,4,6,8,10,11,12};
        int [] b ={1,3,5,7,9,18};

        int [] c = new int[a.length+b.length];
        for (int element : c){
            System.out.print(element+ " ");
        }
        System.out.println();
        merge(c,a,b);
        for (int element : c){
            System.out.print(element+ " ");
        }
        System.out.println();
    }

    public static void merge(int[] c, int[] a, int[] b) {
         int i=0,j=0,k=0;
         while (i<a.length && j<b.length){
             if(a[i]<b[j]) c[k++]=a[i++];
             else c[k++]=b[j++];
         }
         while (i<a.length)   c[k++]=a[i++];
         while (j<b.length)   c[k++]=b[j++];
    }
}
