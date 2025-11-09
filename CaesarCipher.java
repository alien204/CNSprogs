import java.io.PrintStream;
import java.util.Scanner;

public class CaesarCipher {
   public CaesarCipher() {
   }

   public static String encrypt(String var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      char[] var3 = var0.toCharArray();
      int var4 = var3.length;

      for(int var5 = 0; var5 < var4; ++var5) {
         char var6 = var3[var5];
         if (Character.isLetter(var6)) {
            int var7 = Character.isUpperCase(var6) ? 65 : 97;
            var2.append((char)((var6 - var7 + var1) % 26 + var7));
         } else {
            var2.append(var6);
         }
      }

      return var2.toString();
   }

   public static String decrypt(String var0, int var1) {
      return encrypt(var0, 26 - var1);
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter text: ");
      String var2 = var1.nextLine();
      System.out.print("Enter key: ");
      int var3 = var1.nextInt();
      String var4 = encrypt(var2, var3);
      System.out.println("Encrypted: " + var4);
      PrintStream var10000 = System.out;
      String var10001 = decrypt(var4, var3);
      var10000.println("Decrypted: " + var10001);
      var1.close();
   }
}
