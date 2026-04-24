import java.util.*;
class ArrayReverse{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i;
for(i=0;i<n;i++) arr[i]=s.nextInt();
for(i=n-1;i>=0;i--) System.out.print(arr[i]+" ");
}
}