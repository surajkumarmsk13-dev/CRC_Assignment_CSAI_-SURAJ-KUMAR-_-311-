class StackLinkedList{
static class Node{
int d;Node n;
Node(int d){this.d=d;}
}
Node top;
void push(int d){
Node t=new Node(d);
t.n=top;
top=t;
}
void pop(){
if(top!=null){System.out.print(top.d+" ");top=top.n;}
}
public static void main(String[] a){
StackLinkedList s=new StackLinkedList();
s.push(1);s.push(2);s.push(3);
s.pop();s.pop();s.pop();
}
}