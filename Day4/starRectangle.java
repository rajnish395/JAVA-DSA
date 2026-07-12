package Day4;
import java.util.Scanner;
public class starRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Rows: ");
        int rows = sc.nextInt();
        System.out.println("Enter Columns: ");
        int columns = sc.nextInt();
        for(int i=1; i<=rows; i++){
            for(int j=1; j<=columns; j++){
                System.out.print("* ");// i se 1111222233334444, j se 1234123412341234
            }
            System.out.println();
            sc.close();
        }
    }}

