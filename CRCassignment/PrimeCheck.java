import java.util.*;
class PrimeCheck{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,f=1;
if(n<=1) f=0;
for(i=2;i<n;i++){
if(n%i==0){f=0;break;}
}
if(f==1) System.out.println("Prime");
else System.out.println("Not Prime");
}
}