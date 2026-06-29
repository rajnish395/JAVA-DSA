package Day2;
import java.util.Scanner;
public class fourDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        if(num >999 && num <10000) {
            System.out.println("The number is a four-digit number.");
        } else {
            System.out.println("The number is not a four-digit number.");
        }
        sc.close();
    }
}
