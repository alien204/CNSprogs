import java.math.BigInteger;
import java.util.Random;
public class RSAAlgorithm {
private BigInteger n, d, e;
private int bitlen = 1024;
public RSAAlgorithm() {
Random r = new Random();
BigInteger p = BigInteger.probablePrime(bitlen, r);
BigInteger q = BigInteger.probablePrime(bitlen, r);
n = p.multiply(q);
BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
e = BigInteger.valueOf(65537);
d = e.modInverse(phi);
}
public synchronized String encrypt(String message) {
return new BigInteger(message.getBytes()).modPow(e, n).toString();
}
public synchronized String decrypt(String message) {
return new String(new BigInteger(message).modPow(d, n).toByteArray());
}
public static void main(String[] args) {
RSAAlgorithm rsa = new RSAAlgorithm();
String text = "HELLO";
String enc = rsa.encrypt(text);
String dec = rsa.decrypt(enc);
System.out.println("Original: " + text);
System.out.println("Encrypted: " + enc);
System.out.println("Decrypted: " + dec);
}
}