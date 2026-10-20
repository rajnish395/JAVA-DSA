package Arrays;
import java.util.Scanner;

public class sumOfArrElements{
      public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The No");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements");
        int sum = 1;
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
            sum *= arr[i];
            
        }System.out.println(sum);
        sc.close();
    }
}
