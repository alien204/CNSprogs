import java.math.BigInteger;
import java.util.Random;

public class RSAAlgorithm {
   private BigInteger n;
   private BigInteger d;
   private BigInteger e;
   private int bitlen = 1024;

   public RSAAlgorithm() {
      Random var1 = new Random();
      BigInteger var2 = BigInteger.probablePrime(this.bitlen, var1);
      BigInteger var3 = BigInteger.probablePrime(this.bitlen, var1);
      this.n = var2.multiply(var3);
      BigInteger var4 = var2.subtract(BigInteger.ONE).multiply(var3.subtract(BigInteger.ONE));
      this.e = BigInteger.valueOf(65537L);
      this.d = this.e.modInverse(var4);
   }

   public synchronized String encrypt(String var1) {
      return (new BigInteger(var1.getBytes())).modPow(this.e, this.n).toString();
   }

   public synchronized String decrypt(String var1) {
      return new String((new BigInteger(var1)).modPow(this.d, this.n).toByteArray());
   }

   public static void main(String[] var0) {
      RSAAlgorithm var1 = new RSAAlgorithm();
      String var2 = "HELLO";
      String var3 = var1.encrypt(var2);
      String var4 = var1.decrypt(var3);
      System.out.println("Original: " + var2);
      System.out.println("Encrypted: " + var3);
      System.out.println("Decrypted: " + var4);
   }
}
