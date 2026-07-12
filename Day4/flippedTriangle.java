
package Day4;

import java.util.Scanner;

public class flippedTriangle {
   public flippedTriangle() {
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Rows: ");
      int n = sc.nextInt();

      for(int i = 1; i <= n; ++i) {
         for(int j = 1; j <= i; ++j) {
            System.out.print("  ");
         }
         for(int j = i; j <= n; ++j) {
            System.out.print("* ");
         }

         System.out.println();
         sc.close();
      }

   }
}
