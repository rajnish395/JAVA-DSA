package Arrays;

public class passingArrayToMethods{
   public static  void change(int[] arr) { 
      arr[2] = 35;
      
       
    }
    public static void main(String[] args) {
       int [] arr = {10,20,30,40};
       System.out.println(arr[2]);
       change(arr);
       System.out.println(arr[2]);
}
}