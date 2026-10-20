package Arrays;
import java.util.Arrays;
public class shallowDeepCopy{
    public static void main(String [] args){
        int arr [] = {2,4,5,7,9};
        
       // int [] x = arr;

      //  x[1] = 3;

       // System.out.print(arr[1]);

       int [] y = Arrays.copyOf(arr, arr.length);
       y [2] = 8;
       System.out.println(arr[2]);
       System.out.print(y[2]);



    }
}