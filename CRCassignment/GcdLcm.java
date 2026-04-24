import java.util.*;
class GcdLcm{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int x=s.nextInt();
int y=s.nextInt();
int a1=x,b=y,t;
while(b!=0){
t=b;
b=a1%b;
a1=t;
}
int gcd=a1;
int lcm=(x*y)/gcd;
System.out.println(gcd);
System.out.println(lcm);
}
}