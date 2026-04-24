import java.util.*;
class StackArray{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[]=new int[n];
int top=-1;
for(int i=0;i<n;i++){
arr[++top]=s.nextInt();
}
while(top!=-1){
System.out.print(arr[top--]+" ");
}
}
}