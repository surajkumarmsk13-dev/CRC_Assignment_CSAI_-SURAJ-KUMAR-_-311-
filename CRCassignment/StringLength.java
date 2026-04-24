import java.util.*;
class StringLength{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
int count=0;
for(char c: str.toCharArray()) count++;
System.out.println(count);
}
}