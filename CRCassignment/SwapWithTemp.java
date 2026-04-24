import java.util.*;
class SwapWithTemp{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int x=s.nextInt();
int y=s.nextInt();
int t=x;
x=y;
y=t;
System.out.println(x+" "+y);
}
}