import java.util.*;
class PowerRecursion{
static int p(int a,int b){
if(b==0) return 1;
return a*p(a,b-1);
}
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int x=s.nextInt(),y=s.nextInt();
System.out.println(p(x,y));
}
}