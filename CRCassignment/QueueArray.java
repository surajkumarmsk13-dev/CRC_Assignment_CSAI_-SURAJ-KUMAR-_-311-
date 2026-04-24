import java.util.*;
class QueueArray{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int f=0,r=-1;
for(int i=0;i<n;i++){
arr[++r]=s.nextInt();
}
while(f<=r){
System.out.print(arr[f++]+" ");
}
}
}