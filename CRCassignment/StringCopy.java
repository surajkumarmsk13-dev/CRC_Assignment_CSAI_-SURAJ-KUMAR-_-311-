import java.util.*;
class StringCopy{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
char arr[]=str.toCharArray();
String copy="";
for(int i=0;i<arr.length;i++) copy+=arr[i];
System.out.println(copy);
}
}