import java.util.*;
class MatrixDiagonalSum{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int arr[][]=new int[n][n];
int i,sum=0;
for(i=0;i<n;i++){
for(int j=0;j<n;j++) arr[i][j]=s.nextInt();
}
for(i=0;i<n;i++) sum+=arr[i][i];
System.out.println(sum);
}
}