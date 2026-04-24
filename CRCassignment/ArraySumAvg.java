import java.util.*;
class ArraySumAvg{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int i,sum=0;
int arr[]=new int[n];
for(i=0;i<n;i++){arr[i]=s.nextInt();sum+=arr[i];}
System.out.println(sum);
System.out.println(sum/n);
}
}