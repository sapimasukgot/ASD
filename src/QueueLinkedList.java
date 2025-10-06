import java.util.NoSuchElementException;

public class QueueLinkedList {
    doubly d;
    doublyNode front,rear;

    public QueueLinkedList() {
        d = new doubly();
        front = rear = null;
    }
    boolean isEmpty() {
        return d.isEmpty();
    }
    void makeEmpty() {
        d.makeEmpty();
    }
    int size() {
        return d.size();
    }
    void enqueue(Object x) {
        d.addLast(x);
        front=d.head;
        rear=d.tail;
    }
    Object dequeue() throws Exception {
        if(isEmpty()){
            throw new Exception("Queue is empty");
        }
        Object firstData = front.data;
        d.removeFirst();
        front=d.head;
        rear=d.tail;
        return firstData;
    }
    Object getFront() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        Object firstData = front.data;
        return firstData;
    }
    void print() {
        d.printHead();
    }

}
class testQueue {
    public static void main(String[] args) throws Exception {
        QueueLinkedList q = new QueueLinkedList();
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);
        q.dequeue();
        q.print();
    }
}
