import java.util.*;
class PrimeRange{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,j,f;
for(i=2;i<=n;i++){
f=1;
for(j=2;j<i;j++){
if(i%j==0){f=0;break;}
}
if(f==1) System.out.print(i+" ");
}
}
}