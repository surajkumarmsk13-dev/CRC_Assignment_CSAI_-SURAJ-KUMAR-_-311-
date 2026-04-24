import java.util.*;
class EvenOddBitwise{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
if((n&1)==0)
System.out.println("Even");
else
System.out.println("Odd");
}
}