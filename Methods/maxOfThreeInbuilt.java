package Methods;
import java.util.Scanner;
public class maxOfThreeInbuilt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int max = Math.max(a, Math.max(b, c));
        System.out.println("The maximum of the three numbers is: " + max);
        sc.close();
    }
}