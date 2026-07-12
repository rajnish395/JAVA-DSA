package Day3;
import java.util.Scanner;
public class compositenumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int count = 0;
        for( int i=2; i<=n-1; i++){
            if(n%i==0){
                count++;
            }
        }
        if(count>0){
            System.out.println("composite number");
        } else {
            System.out.println("is not a composite number");
        }
        sc.close();
    }
}
