import java.util.*;
public class RailFenceCipher {
public static String encrypt(String text, int key) {
char[][] rail = new char[key][text.length()];
for (char[] row : rail)
Arrays.fill(row, ' ');
boolean dirDown = false;
int row = 0, col = 0;
for (char c : text.toCharArray()) {
if (row == 0 || row == key - 1)
dirDown = !dirDown;
rail[row][col++] = c;
row += dirDown ? 1 : -1;
}
StringBuilder result = new StringBuilder();
for (int i = 0; i < key; i++)
for (int j = 0; j < text.length(); j++)
if (rail[i][j] != ' ') 
result.append(rail[i][j]);
return result.toString();
}
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter text: ");
String text = sc.nextLine();
System.out.print("Enter key: ");
int key = sc.nextInt();
System.out.println("Encrypted: " + encrypt(text, key));
sc.close();
}
}
