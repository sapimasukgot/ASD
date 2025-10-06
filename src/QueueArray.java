public class QueueArray {
    final int sizeAwal = 10;
    Object[]data;
    int front, rear;
    int itemCount;
    public QueueArray() {
        data = new Object[sizeAwal];
        front  = 0;
        rear = -1;
    }
    boolean isEmpty() {
        return itemCount == 0;
    }
    boolean isFull() {
        return itemCount == data.length-1;
    }
    void arrayDoubling(){
        Object[] temp = new Object[data.length*2];
        System.arraycopy(data, 0, temp, 0, data.length);
        data = temp;
    }
    void enqueue(Object item) {
        if (isFull()) {
            arrayDoubling();
        }
        itemCount++;
        data[++rear] = item;
    }
    Object dequeue() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        Object lastData = data[rear];
        for(int i=0; i<itemCount; i++) {
            data[i] = data[i+1];
        }
        data[rear--] = null;
        itemCount--;
        return lastData;
    }
    Object getFront() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        Object firstData = data[front];
        return firstData;
    }
    void print() {
        for(int i=0; i<itemCount; i++) {
            System.out.println(data[i]);
        }
    }
}
class Test12345{
    public static void main(String[] args) throws Exception {
        QueueArray q = new QueueArray();
        q.enqueue("A");
        q.enqueue("B");
        q.dequeue();
        q.print();
    }
}
