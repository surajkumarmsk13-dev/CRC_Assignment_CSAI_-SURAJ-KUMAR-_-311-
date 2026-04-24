import java.util.*;
class StringSort{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
s.nextLine();
String arr[]=new String[n];
for(int i=0;i<n;i++) arr[i]=s.nextLine();
Arrays.sort(arr);
for(int i=0;i<n;i++) System.out.println(arr[i]);
}
}