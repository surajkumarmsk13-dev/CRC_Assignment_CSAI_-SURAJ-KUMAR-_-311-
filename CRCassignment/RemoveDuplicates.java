import java.util.*;
class RemoveDuplicates{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i,j;
for(i=0;i<n;i++) arr[i]=s.nextInt();
for(i=0;i<n;i++){
for(j=i+1;j<n;j++){
if(arr[i]==arr[j]){
for(int k=j;k<n-1;k++) arr[k]=arr[k+1];
n--; j--;
}
}
}
for(i=0;i<n;i++) System.out.print(arr[i]+" ");
}
}