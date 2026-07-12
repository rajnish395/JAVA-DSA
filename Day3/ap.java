package Day3;
import java.util.Scanner;
public class ap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter n value:");
        int n = scanner.nextInt();
        for(int i=2; i<=3*n-1; i+=3){
            System.out.println(i);
        }
        scanner.close();
    }
    
}
