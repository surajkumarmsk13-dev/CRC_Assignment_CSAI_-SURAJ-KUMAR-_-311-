import java.util.*;
class PatternInvertedPyramid{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,j;
for(i=n;i>=1;i--){
for(j=1;j<=i;j++) System.out.print("*");
System.out.println();
}
}
}