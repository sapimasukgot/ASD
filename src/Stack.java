import java.util.EmptyStackException;

public class Stack {
    Object[] stack;
    final int size =10;
    int top;
    public Stack() {
        stack = new Object[size];
        top = -1;
    }
    public boolean isEmpty() {
        return top == -1;
    }
    public boolean isFull() {
        return top == stack.length - 1;
    }
    public void nambahUkuran(){
        Object[] newStack = new Object[stack.length*2];
        System.arraycopy(stack, 0, newStack, 0, stack.length);
        stack = newStack;
    }
    public void push(Object o) {
        if(isFull()) {
            nambahUkuran();
        }
        stack[++top] = o;
    }

    public Object pop(){ //throws EmptyStackException {
        if(isEmpty()) {
            throw new EmptyStackException();
        }
        Object o = stack[top];
        stack[top] = null;
        top--;
        return o;
    }

    public void print(){
        for(int i = 0; i < size; i++){
            System.out.println(stack[i]);
        }
    }
}
class Test {
    public static void main(String[] args) {
        Stack sSs = new Stack();
        sSs.push(1);
        sSs.push(2);
        sSs.push(3);
        sSs.push(4);
        sSs.push(5);
        sSs.push(6);
        sSs.push(7);
        sSs.push(8);
        sSs.push(9);
        sSs.push(10);
        sSs.push(11);
        sSs.print();
    }
}
//private static class StackEmptyException extends Exception{
            //public StackEmptyException{
//    super(StackEmptyException);
//    }
//}
