import java.util.*;
class BubbleSort{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i,j,t;
for(i=0;i<n;i++) arr[i]=s.nextInt();
for(i=0;i<n-1;i++){
for(j=0;j<n-i-1;j++){
if(arr[j]>arr[j+1]){
t=arr[j];
arr[j]=arr[j+1];
arr[j+1]=t;
}
}
}
for(i=0;i<n;i++) System.out.print(arr[i]+" ");
}
}