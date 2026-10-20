package Arrays;
import java.util.Arrays;
public class sortArray{
   public static  void print(int[] arr) { 
      for(int i = 0; i < arr.length; i++){
         System.out.println(arr[i]);
      }
      
       
    }
    public static void main(String[] args) {
       int [] arr = {10,-20,30,40,-7,18};
   
       Arrays.sort(arr);
       print(arr);
}
}