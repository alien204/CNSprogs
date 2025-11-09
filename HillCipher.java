import java.util.Scanner;

public class HillCipher {
   static int[][] key = new int[][]{{3, 3}, {2, 5}};
   static int[][] inverseKey = new int[][]{{15, 17}, {20, 9}};

   public HillCipher() {
   }

   public static String encrypt(String var0) {
      var0 = var0.toUpperCase().replaceAll("[^A-Z]", "");
      if (var0.length() % 2 != 0) {
         var0 = var0 + "X";
      }

      StringBuilder var1 = new StringBuilder();

      for(int var2 = 0; var2 < var0.length(); var2 += 2) {
         int var3 = var0.charAt(var2) - 65;
         int var4 = var0.charAt(var2 + 1) - 65;
         int var5 = (key[0][0] * var3 + key[0][1] * var4) % 26;
         int var6 = (key[1][0] * var3 + key[1][1] * var4) % 26;
         var1.append((char)(var5 + 65)).append((char)(var6 + 65));
      }

      return var1.toString();
   }

   public static String decrypt(String var0) {
      StringBuilder var1 = new StringBuilder();

      for(int var2 = 0; var2 < var0.length(); var2 += 2) {
         int var3 = var0.charAt(var2) - 65;
         int var4 = var0.charAt(var2 + 1) - 65;
         int var5 = (inverseKey[0][0] * var3 + inverseKey[0][1] * var4) % 26;
         int var6 = (inverseKey[1][0] * var3 + inverseKey[1][1] * var4) % 26;
         var1.append((char)(var5 + 65)).append((char)(var6 + 65));
      }

      return var1.toString();
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter message: ");
      String var2 = var1.nextLine();
      String var3 = encrypt(var2);
      System.out.println("Encrypted: " + var3);
      System.out.println("Decrypted: " + decrypt(var3));
      var1.close();
   }
}
