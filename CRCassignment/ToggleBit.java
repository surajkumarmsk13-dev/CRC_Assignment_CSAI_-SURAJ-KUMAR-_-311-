import java.util.*;
class ToggleBit{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int p=s.nextInt();
n=n^(1<<p);
System.out.println(n);
}
}