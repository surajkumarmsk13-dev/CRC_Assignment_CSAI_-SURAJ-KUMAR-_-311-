import java.util.*;
class StringCount{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
int v=0,c=0,d=0,sp=0;
for(int i=0;i<str.length();i++){
char ch=str.charAt(i);
if("aeiouAEIOU".indexOf(ch)!=-1) v++;
else if(Character.isLetter(ch)) c++;
else if(Character.isDigit(ch)) d++;
else if(ch==' ') sp++;
}
System.out.println(v);
System.out.println(c);
System.out.println(d);
System.out.println(sp);
}
}