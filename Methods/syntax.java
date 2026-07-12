package Methods;
import java.util.Scanner;
public class syntax {

    public static void rajnish() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        System.out.println((char)(a+64));
        sc.close();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        System.out.println((char)(b+96));
        rajnish();// isko jha rakhoge waha se call hoga
        sc.close();
    }
}