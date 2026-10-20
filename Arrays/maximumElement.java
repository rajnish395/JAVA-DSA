package Arrays;

public class maximumElement{

    public static void main(String [] args){
      int arr[] = {2,9,8,7,6};
      int max = arr[0];
      for(int i=0; i<arr.length; i++){
        if(arr[i]>max)// fro minimum use <
        max = arr[i];
        
      }System.out.println(max);
    }
}