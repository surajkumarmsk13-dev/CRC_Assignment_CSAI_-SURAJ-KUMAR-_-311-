import java.util.*;
class QuadraticRoots{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
double x=s.nextDouble();
double y=s.nextDouble();
double z=s.nextDouble();
double d=y*y-4*x*z;
if(d>=0){
double r1=(-y+Math.sqrt(d))/(2*x);
double r2=(-y-Math.sqrt(d))/(2*x);
System.out.println(r1);
System.out.println(r2);
}else{
System.out.println("No real roots");
}
}
}