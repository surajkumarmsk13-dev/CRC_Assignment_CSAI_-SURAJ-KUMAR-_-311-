import java.util.*;
class LargestOfThree{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int a1=s.nextInt();
int b=s.nextInt();
int c=s.nextInt();
if(a1>b && a1>c) System.out.println(a1);
else if(b>c) System.out.println(b);
else System.out.println(c);
}
}