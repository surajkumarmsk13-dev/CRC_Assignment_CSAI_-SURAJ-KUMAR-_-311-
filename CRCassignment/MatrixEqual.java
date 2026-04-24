import java.util.*;
class MatrixEqual{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int r=s.nextInt(),c=s.nextInt();
int a1[][]=new int[r][c];
int b[][]=new int[r][c];
int i,j,f=1;
for(i=0;i<r;i++)for(j=0;j<c;j++) a1[i][j]=s.nextInt();
for(i=0;i<r;i++)for(j=0;j<c;j++) b[i][j]=s.nextInt();
for(i=0;i<r;i++){
for(j=0;j<c;j++){
if(a1[i][j]!=b[i][j]){f=0;break;}
}
}
if(f==1) System.out.println("Equal");
else System.out.println("Not Equal");
}
}