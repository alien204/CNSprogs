import java.math.BigInteger;
public class DiffieHellman {
public static void main(String[] args) {
BigInteger P = new BigInteger("23");
BigInteger G = new BigInteger("5");
BigInteger a = new BigInteger("6");
BigInteger A = G.modPow(a, P);
BigInteger b = new BigInteger("15");
BigInteger B = G.modPow(b, P);
BigInteger key1 = B.modPow(a, P);
BigInteger key2 = A.modPow(b, P);
System.out.println("Alice's key: " + key1);
System.out.println("Bob's key: " + key2);
}
}
