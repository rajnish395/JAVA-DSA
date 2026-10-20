package Methods;
import java.util.Scanner;
public class NcrUsingFunction {

    public static int f(int x){
        int fact = 1 ;

        for(int i = 1; i <= x; i++){
            fact*=i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();
        System.out.println("Enter r");
        int r = sc.nextInt();
       
        int ncr = f(n)/f(r)*f(n-r);
        System.out.println(ncr);

        int npr = f(n)/f(n-r);
        System.out.println(npr);
        
    sc.close();
    }
    
}