import java.util.*;
class RecursionGCD{
static int g(int a,int b){
if(b==0) return a;
return g(b,a%b);
}
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int x=s.nextInt(),y=s.nextInt();
System.out.println(g(x,y));
}
}