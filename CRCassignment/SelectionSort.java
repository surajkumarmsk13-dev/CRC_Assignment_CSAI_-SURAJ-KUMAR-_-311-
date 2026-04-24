import java.util.*;
class SelectionSort{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i,j,min,t;
for(i=0;i<n;i++) arr[i]=s.nextInt();
for(i=0;i<n-1;i++){
min=i;
for(j=i+1;j<n;j++){
if(arr[j]<arr[min]) min=j;
}
t=arr[min];
arr[min]=arr[i];
arr[i]=t;
}
for(i=0;i<n;i++) System.out.print(arr[i]+" ");
}
}