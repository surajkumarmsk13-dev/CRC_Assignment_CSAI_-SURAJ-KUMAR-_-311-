class DoublyLinkedList{
static class Node{
int d;Node p,n;
Node(int d){this.d=d;}
}
Node head;
void add(int d){
Node t=new Node(d);
if(head==null) head=t;
else{
Node c=head;
while(c.n!=null) c=c.n;
c.n=t;t.p=c;
}
}
void print(){
Node c=head;
while(c!=null){System.out.print(c.d+" ");c=c.n;}
}
public static void main(String[] a){
DoublyLinkedList l=new DoublyLinkedList();
l.add(1);l.add(2);l.add(3);
l.print();
}
}