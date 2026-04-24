import java.util.*;
class SumOfDigits{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int r,sum=0;
while(n>0){
r=n%10;
sum=sum+r;
n=n/10;
}
System.out.println(sum);
}
}