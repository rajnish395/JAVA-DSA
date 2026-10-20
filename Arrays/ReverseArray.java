package Arrays;
public class ReverseArray{  //  Two pointer or Two Variable Technique
  public static void main(String[] args){
      int arr [] = {2,4,5,7,8,9};
      int n = arr.length;
      int i = 0, j =n-1;// for reversing from one index to naother write like i = 2 to j = 5 
  
      while(i<j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        i++;
        j--;

      }

      for(int e : arr){
        System.out.print(e + " ");
      }
  }
}