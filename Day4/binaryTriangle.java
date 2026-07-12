// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package Day4;

import java.util.Scanner;

public class binaryTriangle {
   public binaryTriangle() {
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter Rows: ");
      int n = sc.nextInt();

      for(int i = 0; i <= n; ++i) {
         for(int j = 1; j <= i; ++j) {
            if (i==j || j==i || (i+j)%2==0) {
               System.out.print("1 ");
            } else {
               System.out.print("0 ");
            }
         }
         System.out.println();
         sc.close();
      }
   }
}
