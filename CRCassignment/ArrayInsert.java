import java.util.*;
class ArrayInsert{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n+1];
int i;
for(i=0;i<n;i++) arr[i]=s.nextInt();
int pos=s.nextInt();
int val=s.nextInt();
for(i=n;i>pos;i--) arr[i]=arr[i-1];
arr[pos]=val;
for(i=0;i<=n;i++) System.out.print(arr[i]+" ");
}
}