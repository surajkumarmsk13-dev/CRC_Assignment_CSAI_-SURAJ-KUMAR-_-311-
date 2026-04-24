import java.util.*;
class RemoveNonAlpha{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
String res="";
for(int i=0;i<str.length();i++){
char c=str.charAt(i);
if(Character.isLetter(c)) res+=c;
}
System.out.println(res);
}
}