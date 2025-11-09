import java.util.*;
public class Playfair {
static char[][] m = new char[5][5];
static void genMatrix(String key) {
key = key.toUpperCase().replace("J","I");
String s=""; boolean[] used=new boolean[26];
for(char c:key.toCharArray()) if(c>='A'&&c<='Z'&&!used[c-'A']){s+=c; used[c-'A']=true;}
for(char c='A';c<='Z';c++) if(c!='J'&&!used[c-'A']) s+=c;
int k=0; for(int i=0;i<5;i++) for(int j=0;j<5;j++) m[i][j]=s.charAt(k++);
}
static int[] pos(char c){ if(c=='J')c='I';
for(int i=0;i<5;i++) for(int j=0;j<5;j++) if(m[i][j]==c) return new int[]{i,j};
return null;
}
static String enc(String t){
t=t.toUpperCase().replace("J","I").replaceAll("[^A-Z]","");
if(t.length()%2!=0) t+="X";
String r="";
for(int i=0;i<t.length();i+=2){
int[] a=pos(t.charAt(i)), b=pos(t.charAt(i+1));
if(a[0]==b[0]){ r+=m[a[0]][(a[1]+1)%5]; r+=m[b[0]][(b[1]+1)%5]; }
else if(a[1]==b[1]){ r+=m[(a[0]+1)%5][a[1]]; r+=m[(b[0]+1)%5][b[1]]; }
else{ r+=m[a[0]][b[1]]; r+=m[b[0]][a[1]]; }
}
return r;
}
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Key: "); genMatrix(sc.nextLine());
System.out.print("Msg: "); String msg=sc.nextLine();
System.out.println("Encrypted: "+enc(msg));
sc.close();
}
}
