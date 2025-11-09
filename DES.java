import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class DES {
   public DES() {
   }

   public static void main(String[] var0) {
      try {
         KeyGenerator var1 = KeyGenerator.getInstance("DES");
         SecretKey var2 = var1.generateKey();
         Cipher var3 = Cipher.getInstance("DES/ECB/PKCS5Padding");
         String var4 = "HELLODES";
         System.out.println("Plain Text: " + var4);
         var3.init(1, var2);
         byte[] var5 = var3.doFinal(var4.getBytes());
         String var6 = Base64.getEncoder().encodeToString(var5);
         System.out.println("Encrypted Text (Ciphertext): " + var6);
         var3.init(2, var2);
         byte[] var7 = var3.doFinal(Base64.getDecoder().decode(var6));
         String var8 = new String(var7);
         System.out.println("Decrypted Text: " + var8);
         System.out.println("Secret Key (Base64): " + Base64.getEncoder().encodeToString(var2.getEncoded()));
      } catch (Exception var9) {
         var9.printStackTrace();
      }

   }
}
