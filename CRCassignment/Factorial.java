import java.util.*;
class Factorial{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int f=1,i;
for(i=1;i<=n;i++) f=f*i;
System.out.println(f);
}
}