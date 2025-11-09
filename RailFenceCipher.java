import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

public class RailFenceCipher {
   public RailFenceCipher() {
   }

   public static String encrypt(String var0, int var1) {
      char[][] var2 = new char[var1][var0.length()];
      char[][] var3 = var2;
      int var4 = var2.length;

      int var5;
      char[] var6;
      for(var5 = 0; var5 < var4; ++var5) {
         var6 = var3[var5];
         Arrays.fill(var6, ' ');
      }

      boolean var10 = false;
      var4 = 0;
      var5 = 0;
      var6 = var0.toCharArray();
      int var7 = var6.length;

      int var8;
      for(var8 = 0; var8 < var7; ++var8) {
         char var9 = var6[var8];
         if (var4 == 0 || var4 == var1 - 1) {
            var10 = !var10;
         }

         var2[var4][var5++] = var9;
         var4 += var10 ? 1 : -1;
      }

      StringBuilder var11 = new StringBuilder();

      for(var7 = 0; var7 < var1; ++var7) {
         for(var8 = 0; var8 < var0.length(); ++var8) {
            if (var2[var7][var8] != ' ') {
               var11.append(var2[var7][var8]);
            }
         }
      }

      return var11.toString();
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter text: ");
      String var2 = var1.nextLine();
      System.out.print("Enter key: ");
      int var3 = var1.nextInt();
      PrintStream var10000 = System.out;
      String var10001 = encrypt(var2, var3);
      var10000.println("Encrypted: " + var10001);
      var1.close();
   }
}
