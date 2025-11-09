import java.util.Scanner;
public class HillCipher {
static int[][] key = {{3, 3}, {2, 5}};
static int[][] inverseKey = {{15, 17}, {20, 9}}; // modulo 26 inverse
public static String encrypt(String msg) {
msg = msg.toUpperCase().replaceAll("[^A-Z]", "");
if (msg.length() % 2 != 0) msg += "X";
StringBuilder cipher = new StringBuilder();
for (int i = 0; i < msg.length(); i += 2) {
int x1 = msg.charAt(i) - 'A';
int x2 = msg.charAt(i+1) - 'A';
int y1 = (key[0][0]*x1 + key[0][1]*x2) % 26;
int y2 = (key[1][0]*x1 + key[1][1]*x2) % 26;
cipher.append((char)(y1 + 'A')).append((char)(y2 + 'A'));
}
return cipher.toString();
}
public static String decrypt(String msg) {
StringBuilder plain = new StringBuilder();
for (int i = 0; i < msg.length(); i += 2) {
int x1 = msg.charAt(i) - 'A';
int x2 = msg.charAt(i+1) - 'A';
int y1 = (inverseKey[0][0]*x1 + inverseKey[0][1]*x2) % 26;
int y2 = (inverseKey[1][0]*x1 + inverseKey[1][1]*x2) % 26;
plain.append((char)(y1 + 'A')).append((char)(y2 + 'A'));
}
return plain.toString();
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter message: ");
String msg = sc.nextLine();
String encrypted = encrypt(msg);
System.out.println("Encrypted: " + encrypted);
System.out.println("Decrypted: " + decrypt(encrypted));
sc.close();
}
}