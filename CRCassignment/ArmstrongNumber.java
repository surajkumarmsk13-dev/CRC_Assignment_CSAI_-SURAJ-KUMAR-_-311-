import java.util.*;
class ArmstrongNumber{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int t=n,r,sum=0;
while(n>0){
r=n%10;
sum=sum+r*r*r;
n=n/10;
}
if(sum==t) System.out.println("Armstrong");
else System.out.println("Not Armstrong");
}
}