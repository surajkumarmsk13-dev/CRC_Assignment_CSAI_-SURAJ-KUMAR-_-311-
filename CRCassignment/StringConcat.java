import java.util.*;
class StringConcat{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String a1=s.nextLine();
String b=s.nextLine();
String res="";
for(int i=0;i<a1.length();i++) res+=a1.charAt(i);
for(int i=0;i<b.length();i++) res+=b.charAt(i);
System.out.println(res);
}
}