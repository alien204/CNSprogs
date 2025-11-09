import java.util.Scanner;
public class VigenereCipher {
public static String encrypt(String text, String key) {
StringBuilder result = new StringBuilder();
key = key.toUpperCase();
int n = key.length();
for (int i = 0; i < text.length(); i++) {
char c = text.charAt(i);
if (Character.isLetter(c)) {
char base = Character.isUpperCase(c) ? 'A' : 'a';
int shift = key.charAt(i % n) - 'A';
result.append((char) ((c - base + shift) % 26 + base));
} else {
result.append(c);
}
}
return result.toString();
}
public static String decrypt(String text, String key) {
StringBuilder result = new StringBuilder();
key = key.toUpperCase();
int n = key.length();
for (int i = 0; i < text.length(); i++) {
char c = text.charAt(i);
if (Character.isLetter(c)) {
char base = Character.isUpperCase(c) ? 'A' : 'a';
int shift = key.charAt(i % n) - 'A';
result.append((char) ((c - base - shift + 26) % 26 + base));
} else {
result.append(c);
}
}
return result.toString();
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter text: ");
String text = sc.nextLine();
System.out.print("Enter key: ");
String key = sc.nextLine();
String encrypted = encrypt(text, key);
System.out.println("Encrypted: " + encrypted);
System.out.println("Decrypted: " + decrypt(encrypted, key));
sc.close();
}
}
