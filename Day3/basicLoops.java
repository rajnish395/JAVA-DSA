package Day3;
import java.util.Scanner;
public class basicLoops {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        for( int i=0; i<=n; i++){
            int count = i;
            System.out.println(count);
        }
        sc.close();
    }
}
