package Day2;
import java.util.Scanner;
public class sidesOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First side");
        int a = sc.nextInt();
        System.out.println("Enter Second side");
        int b = sc.nextInt();
        System.out.println("Enter Third side");
        int c = sc.nextInt();

        if(a+b > c && a+c >b && b+c > a) {
            
            System.out.println("The sides can form a triangle.");
        } else {
            System.out.println("The sides cannot form a triangle.");
        }
        sc.close();
        
    }
}
