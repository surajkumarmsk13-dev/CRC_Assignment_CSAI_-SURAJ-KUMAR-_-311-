class CallByValueRef{
void change(int x){x=100;}
public static void main(String[] a){
CallByValueRef o=new CallByValueRef();
int x=10;
o.change(x);
System.out.println(x);
}
}