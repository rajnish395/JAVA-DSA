import java.util.Scanner;

public class inputtaking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.println("Hello, " + name + "!");

        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        System.out.println("You are " + age + " years old.");

        System.out.println( "Enter radius of circle: ");
        double radius = sc.nextDouble();
        System.out.println("Area of circle: " + (3.14 * radius * radius));

        System.out.print("Enter length of rectangle: ");
        int l = sc.nextInt();
        System.out.print("Enter breadth of rectangle: ");
        int b = sc.nextInt();
        
        System.out.println("Area of rectangle: " + (l * b));

        System.out.println("Enter First number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter Second number: ");
        int num2 = sc.nextInt();
        System.out.println("Sum: " + (num1 + num2));
        sc.close();
    }
}
