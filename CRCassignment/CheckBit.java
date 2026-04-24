import java.util.*;
class CheckBit{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int p=s.nextInt();
if((n & (1<<p))!=0) System.out.println("Set");
else System.out.println("Not Set");
}
}