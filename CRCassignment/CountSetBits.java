import java.util.*;
class CountSetBits{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int c=0;
while(n>0){
c+=n&1;
n=n>>1;
}
System.out.println(c);
}
}