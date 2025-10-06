public class StackLinkedList {
    doubly d;
    doublyNode top;

    public StackLinkedList() {
        d = new doubly();
        top = null;
    }

    public boolean isEmpty() {
        return d.isEmpty();
    }

    public int size() {
        return d.size();
    }

    public void push(int x) {
        d.addLast(x);
        top = d.tail;
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        int temp = (int) top.data;
        d.removeLast();
        top = d.tail;
        return temp;
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        top = d.tail;
        return (int) top.data;
    }
}