import java.util.*;
class BalancedParentheses{
public static void main(String[] a){
Scanner s=new Scanner(System.in);
String str=s.nextLine();
Stack<Character> st=new Stack<>();
for(int i=0;i<str.length();i++){
char c=str.charAt(i);
if(c=='(') st.push(c);
else if(c==')'){
if(st.empty()){System.out.println("Not Balanced");return;}
st.pop();
}
}
if(st.empty()) System.out.println("Balanced");
else System.out.println("Not Balanced");
}
}