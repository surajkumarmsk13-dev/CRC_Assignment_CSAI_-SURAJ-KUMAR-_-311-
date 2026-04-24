import java.util.*;
class PatternFullPyramid{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,j,k;
for(i=1;i<=n;i++){
for(j=1;j<=n-i;j++) System.out.print(" ");
for(k=1;k<=2*i-1;k++) System.out.print("*");
System.out.println();
}
}
}