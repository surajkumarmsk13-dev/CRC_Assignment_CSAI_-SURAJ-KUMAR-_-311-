import java.util.*;
class BinarySearch{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i;
for(i=0;i<n;i++) arr[i]=s.nextInt();
int x=s.nextInt();
int l=0,h=n-1,mid,f=0;
while(l<=h){
mid=(l+h)/2;
if(arr[mid]==x){System.out.println(mid);f=1;break;}
else if(arr[mid]<x) l=mid+1;
else h=mid-1;
}
if(f==0) System.out.println(-1);
}
}