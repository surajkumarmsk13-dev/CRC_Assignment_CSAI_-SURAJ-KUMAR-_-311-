import java.util.*;
class RotateArray{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i;
for(i=0;i<n;i++) arr[i]=s.nextInt();
int k=s.nextInt();
for(int r=0;r<k;r++){
int temp=arr[0];
for(i=0;i<n-1;i++) arr[i]=arr[i+1];
arr[n-1]=temp;
}
for(i=0;i<n;i++) System.out.print(arr[i]+" ");
}
}