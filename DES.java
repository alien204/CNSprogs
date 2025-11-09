import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;
public class DES {
public static void main(String[] args) {
try {
// Step 1: Generate a DES key
KeyGenerator keyGen = KeyGenerator.getInstance("DES");
SecretKey secretKey = keyGen.generateKey();
// Step 2: Create Cipher instance for DES
Cipher desCipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
// Step 3: Input plaintext
String plainText = "HELLODES";
System.out.println("Plain Text: " + plainText);
// Step 4: Encryption
desCipher.init(Cipher.ENCRYPT_MODE, secretKey);
byte[] encryptedBytes = desCipher.doFinal(plainText.getBytes());
String encryptedText = Base64.getEncoder().encodeToString(encryptedBytes);
System.out.println("Encrypted Text (Ciphertext): " + encryptedText);
// Step 5: Decryption
desCipher.init(Cipher.DECRYPT_MODE, secretKey);
byte[] decryptedBytes =
desCipher.doFinal(Base64.getDecoder().decode(encryptedText));
String decryptedText = new String(decryptedBytes);
System.out.println("Decrypted Text: " + decryptedText);
// Step 6: Key display
System.out.println("Secret Key (Base64): " +
Base64.getEncoder().encodeToString(secretKey.getEncoded()));
} catch (Exception e) {
e.printStackTrace();
}
}
}