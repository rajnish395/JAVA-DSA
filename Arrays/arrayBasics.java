package Arrays;

public class arrayBasics {
     public static void main(String[] args) {       // Arrays are mutable
       /* int[] a = {1,2,3,4,5,6,7,8,9,10};
        //indexing
        System.out.println(a[4]);
        //updating element
        a[4] = 55;
        System.out.println(a[4]);*/

        // second method of initiallization

        int [] arr = new int [4];
          
        arr[0] = 4;
        arr[1] = 5;
        arr[2] = 6;
        arr[3] = 7;

        for(int i=0; i<=arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}