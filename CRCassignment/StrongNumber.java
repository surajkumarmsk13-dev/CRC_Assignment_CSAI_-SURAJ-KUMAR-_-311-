import java.util.*;
class StrongNumber{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int t=n,r,sum=0,i,f;
while(n>0){
r=n%10;
f=1;
for(i=1;i<=r;i++) f=f*i;
sum=sum+f;
n=n/10;
}
if(sum==t) System.out.println("Strong");
else System.out.println("Not Strong");
}
}