import java.util.*;
class RecursionReverseSentence{
static void rev(String[] w,int i){
if(i<0) return;
System.out.print(w[i]+" ");
rev(w,i-1);
}
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
String w[]=str.split(" ");
rev(w,w.length-1);
}
}