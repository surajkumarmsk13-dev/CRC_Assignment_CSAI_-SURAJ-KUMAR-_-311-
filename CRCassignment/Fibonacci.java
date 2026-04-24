import java.util.*;
class Fibonacci{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int a1=0,b=1,c,i;
for(i=1;i<=n;i++){
System.out.print(a1+" ");
c=a1+b;
a1=b;
b=c;
}
}
}