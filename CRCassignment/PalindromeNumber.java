import java.util.*;
class PalindromeNumber{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int t=n,r,rev=0;
while(n>0){
r=n%10;
rev=rev*10+r;
n=n/10;
}
if(t==rev) System.out.println("Palindrome");
else System.out.println("Not Palindrome");
}
}