// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package Day4;

import java.util.Scanner;

public class floydTriangle {
   public floydTriangle() {
   }

   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter n: ");
      int n = sc.nextInt();

      int num = 1;

      for(int i = 1; i <= n; ++i) {
         for(int j = 1; j <= i; ++j) {
            System.out.print(num+" ");
            num++;
         }

         System.out.println();
         sc.close();
      }

   }
}
