import java.util.*;
class TowerOfHanoi{
static void toh(int n,char a,char b,char c){
if(n>0){
toh(n-1,a,c,b);
System.out.println(a+" "+c);
toh(n-1,b,a,c);
}
}
public static void main(String[] a){
Scanner s=new Scanner(System.in);
int n=s.nextInt();
toh(n,'A','B','C');
}
}