package Arrays;
import java.util.Scanner;

public class defaultValues{
public static void main(String [] args){
    Scanner sc = new Scanner(System.in);

    /*int[] arr = new int [8];  // default values
    for(int i = 0; i <8; i++){
       System.out.println(arr[i]); */

       int[] arr = new int [8];  // default values
    for(int i = 0; i < 8; i++){
        arr[i] = sc.nextInt();
        System.out.print(arr[i]+" ");//also we can do mathematical operations with print values.
    }
    sc.close();
}

}