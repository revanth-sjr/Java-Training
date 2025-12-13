// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class S2Q9_perimeter_of_rectangle {
   public S2Q9_perimeter_of_rectangle() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.println("Enter the lenght of thr triangle: ");
      int var2 = var1.nextInt();
      System.out.println("Enter the breadth of the  triangle: ");
      int var3 = var1.nextInt();
      int var4 = 2 * var2 * var3;
      System.out.printf("Perimeter of the triangle: %d\n", var4);
   }
}
