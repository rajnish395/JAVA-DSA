package Day2;
import java.util.Scanner;
public class isInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        double num = sc.nextDouble();
        int x = (int) num;
        if(num == x) {
            System.out.println("The number is an integer.");
        } else {
            System.out.println("The number is not an integer.");
        }
        sc.close();
    }
}
