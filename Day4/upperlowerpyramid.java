package Day4;
import java.util.Scanner;
public class upperlowerpyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n: ");
        int n = sc.nextInt();
        int k = n-1;
         for(int i = 1; i<= n-1; i++) {
            for(int j = i; j <= n-1; j++) {
                System.out.print("  ");
            }
            for(int j = 1; j <= i*2-1; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
                
        for(int x = 1; x<= n; x++) {
            for(int j = 1; j <= x-1; j++) {
                System.out.print("  ");
            }
            for(int j = 1; j <= n+k; j++) {
                System.out.print("* ");  
            }
            k-=2;
            System.out.println();
        }
        sc.close();

    }}