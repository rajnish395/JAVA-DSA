package Day4;
import java.util.Scanner;
public class verticalFlippednums{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Rows: ");
        int n = sc.nextInt();
      
        for(int i = 1; i <= n; ++i) {
            for(int j = i; j <= n-1; ++j) {
                    System.out.print("  ");  
            }
            for(int j = 1; j <= n; ++j) {
                
                    System.out.print((char)(i+96) + " ");
                
            }
            System.out.println();
            
        }sc.close();
    }
}