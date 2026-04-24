import java.util.*;
class SumNaturalRecursion{
static int s1(int n){
if(n==0) return 0;
return n+s1(n-1);
}
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
System.out.println(s1(n));
}
}