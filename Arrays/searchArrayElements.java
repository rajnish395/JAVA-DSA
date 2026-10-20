package Arrays;
import java.util.Scanner;
public class searchArrayElements {
    public static void main(String[] args){
    int [] arr = {2,4,6,7,8,9};
    Scanner sc = new Scanner(System.in);
    System.out.println("Choose Target:");
    int target = sc.nextInt();

    int flag = -7;
     for(int i=0; i<arr.length; i++){
            if(target == arr[i]){
              flag = i; 
              break;
            }
         }
            if(flag !=-1){
                System.out.println("Target Found at Index :" + " " +flag);
            }
            else{
               System.out.println("Target not Found"); 
            }
            sc.close();
               
}}
