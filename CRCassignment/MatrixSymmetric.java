import java.util.*;
class MatrixSymmetric{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[][]=new int[n][n];
int i,j,f=1;
for(i=0;i<n;i++)for(j=0;j<n;j++) arr[i][j]=s.nextInt();
for(i=0;i<n;i++){
for(j=0;j<n;j++){
if(arr[i][j]!=arr[j][i]){f=0;break;}
}
}
if(f==1) System.out.println("Symmetric");
else System.out.println("Not Symmetric");
}
}