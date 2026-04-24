import java.util.*;
class MatrixAddition{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int r=s.nextInt(),c=s.nextInt();
int a1[][]=new int[r][c];
int b[][]=new int[r][c];
int i,j;
for(i=0;i<r;i++)for(j=0;j<c;j++) a1[i][j]=s.nextInt();
for(i=0;i<r;i++)for(j=0;j<c;j++) b[i][j]=s.nextInt();
for(i=0;i<r;i++){
for(j=0;j<c;j++) System.out.print((a1[i][j]+b[i][j])+" ");
System.out.println();
}
}
}