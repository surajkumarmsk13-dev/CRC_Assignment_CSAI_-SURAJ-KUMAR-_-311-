import java.util.*;
class InterestCalculator{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
double p=s.nextDouble();
double r=s.nextDouble();
double t=s.nextDouble();
double si=(p*r*t)/100;
double ci=p*Math.pow(1+r/100,t)-p;
System.out.println(si);
System.out.println(ci);
}
}