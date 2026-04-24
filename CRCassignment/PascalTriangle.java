import java.util.*;
class PascalTriangle{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,j;
for(i=0;i<n;i++){
int num=1;
for(j=0;j<=i;j++){
System.out.print(num+" ");
num=num*(i-j)/(j+1);
}
System.out.println();
}
}
}