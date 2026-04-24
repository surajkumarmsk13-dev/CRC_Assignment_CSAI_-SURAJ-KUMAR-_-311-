import java.util.*;
class MergeArrays{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int m=s.nextInt();
int a1[]=new int[n];
int a2[]=new int[m];
int i;
for(i=0;i<n;i++) a1[i]=s.nextInt();
for(i=0;i<m;i++) a2[i]=s.nextInt();
int res[]=new int[n+m];
for(i=0;i<n;i++) res[i]=a1[i];
for(i=0;i<m;i++) res[n+i]=a2[i];
for(i=0;i<n+m;i++) System.out.print(res[i]+" ");
}
}