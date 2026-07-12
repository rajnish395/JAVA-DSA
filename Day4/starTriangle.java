
package Day4;

import java.util.Scanner;

public class starTriangle {
   public starTriangle() {
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Rows: ");
      int n = sc.nextInt();

      for(int i = 1; i <= n; ++i) {
         for(int j = 1; j <= i; ++j) {
            System.out.print((char)(j+96)+" ");// j se 1 123 1234 i se 1 22 333 4444 (char)(i+64) + " " se A AB ABC ABCD
         }

         System.out.println();
         sc.close();
      }

   }
}
