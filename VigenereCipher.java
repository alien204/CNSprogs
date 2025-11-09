import java.io.PrintStream;
import java.util.Scanner;

public class VigenereCipher {
   public VigenereCipher() {
   }

   public static String encrypt(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var1 = var1.toUpperCase();
      int var3 = var1.length();

      for(int var4 = 0; var4 < var0.length(); ++var4) {
         char var5 = var0.charAt(var4);
         if (Character.isLetter(var5)) {
            int var6 = Character.isUpperCase(var5) ? 65 : 97;
            int var7 = var1.charAt(var4 % var3) - 65;
            var2.append((char)((var5 - var6 + var7) % 26 + var6));
         } else {
            var2.append(var5);
         }
      }

      return var2.toString();
   }

   public static String decrypt(String var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var1 = var1.toUpperCase();
      int var3 = var1.length();

      for(int var4 = 0; var4 < var0.length(); ++var4) {
         char var5 = var0.charAt(var4);
         if (Character.isLetter(var5)) {
            int var6 = Character.isUpperCase(var5) ? 65 : 97;
            int var7 = var1.charAt(var4 % var3) - 65;
            var2.append((char)((var5 - var6 - var7 + 26) % 26 + var6));
         } else {
            var2.append(var5);
         }
      }

      return var2.toString();
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter text: ");
      String var2 = var1.nextLine();
      System.out.print("Enter key: ");
      String var3 = var1.nextLine();
      String var4 = encrypt(var2, var3);
      System.out.println("Encrypted: " + var4);
      PrintStream var10000 = System.out;
      String var10001 = decrypt(var4, var3);
      var10000.println("Decrypted: " + var10001);
      var1.close();
   }
}
