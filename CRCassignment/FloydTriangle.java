import java.util.*;
class FloydTriangle{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,j,k=1;
for(i=1;i<=n;i++){
for(j=1;j<=i;j++){
System.out.print(k+" ");
k++;
}
System.out.println();
}
}
}