package Day3;
import java.util.Scanner;
public class sumDigitsCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number");
        int n = sc.nextInt();
        int sum = 0;
        
           while(n!=0){
              sum += (n%10);
            n/= 10;
        
            }
            System.out.println(sum);
            sc.close();
        }
    }