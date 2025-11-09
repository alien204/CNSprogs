import java.math.BigInteger;

public class DiffieHellman {
   public DiffieHellman() {
   }

   public static void main(String[] var0) {
      BigInteger var1 = new BigInteger("23");
      BigInteger var2 = new BigInteger("5");
      BigInteger var3 = new BigInteger("6");
      BigInteger var4 = var2.modPow(var3, var1);
      BigInteger var5 = new BigInteger("15");
      BigInteger var6 = var2.modPow(var5, var1);
      BigInteger var7 = var6.modPow(var3, var1);
      BigInteger var8 = var4.modPow(var5, var1);
      System.out.println("Alice's key: " + String.valueOf(var7));
      System.out.println("Bob's key: " + String.valueOf(var8));
   }
}
