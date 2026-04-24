class ReverseLinkedList{
static class Node{
int d;Node n;
Node(int d){this.d=d;}
}
Node head;
void add(int d){
Node t=new Node(d);
t.n=head;
head=t;
}
void print(){
Node c=head;
while(c!=null){System.out.print(c.d+" ");c=c.n;}
}
public static void main(String[] a){
ReverseLinkedList l=new ReverseLinkedList();
l.add(1);l.add(2);l.add(3);
l.print();
}
}