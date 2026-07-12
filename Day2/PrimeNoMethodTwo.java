package Day2;
import java.util.Scanner;
public class PrimeNoMethodTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int divisor = 0;
        for(int i=1; i<=n; i++){
            if(n%i==0){
                divisor++;
            }
        }
        if(divisor==2){
            System.out.println("The number is prime.");
        } else {
            System.out.println("The number is not prime.");
        }
        sc.close();
    }
}