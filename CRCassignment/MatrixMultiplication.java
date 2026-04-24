import java.util.*;
class MatrixMultiplication{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int r1=s.nextInt(),c1=s.nextInt();
int r2=s.nextInt(),c2=s.nextInt();
int a1[][]=new int[r1][c1];
int b[][]=new int[r2][c2];
int i,j,k;
for(i=0;i<r1;i++)for(j=0;j<c1;j++) a1[i][j]=s.nextInt();
for(i=0;i<r2;i++)for(j=0;j<c2;j++) b[i][j]=s.nextInt();
int res[][]=new int[r1][c2];
for(i=0;i<r1;i++){
for(j=0;j<c2;j++){
for(k=0;k<c1;k++) res[i][j]+=a1[i][k]*b[k][j];
System.out.print(res[i][j]+" ");
}
System.out.println();
}
}
}