import java.util.*;
class LinearSearch{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i,x,f=0;
for(i=0;i<n;i++) arr[i]=s.nextInt();
x=s.nextInt();
for(i=0;i<n;i++){
if(arr[i]==x){System.out.println(i);f=1;break;}
}
if(f==0) System.out.println(-1);
}
}