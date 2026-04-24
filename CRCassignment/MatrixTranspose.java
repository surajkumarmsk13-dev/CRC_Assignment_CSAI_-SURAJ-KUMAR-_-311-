import java.util.*;
class MatrixTranspose{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int r=s.nextInt(),c=s.nextInt();
int arr[][]=new int[r][c];
int i,j;
for(i=0;i<r;i++)for(j=0;j<c;j++) arr[i][j]=s.nextInt();
for(i=0;i<c;i++){
for(j=0;j<r;j++) System.out.print(arr[j][i]+" ");
System.out.println();
}
}
}