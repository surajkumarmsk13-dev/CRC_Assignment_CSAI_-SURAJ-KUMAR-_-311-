import java.util.*;
class ArrayMinMax{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int i;
for(i=0;i<n;i++) arr[i]=s.nextInt();
int min=arr[0],max=arr[0];
for(i=1;i<n;i++){
if(arr[i]<min) min=arr[i];
if(arr[i]>max) max=arr[i];
}
System.out.println(min);
System.out.println(max);
}
}