package Bab_4;

public class SLL {
    Node head,tail;
    int size=0;

    void inisialisasi(){
        head=null;
    }
    boolean isEmpty(){
        return (size==0);
    }
    int size(){
        return size;
    }
    void addFirst(Node input){
        if (isEmpty()){
            head=input;
            tail=input;
        }
        else{
            input.next = head;
            head = input;
        } size++;
    }
    void addLast(Node input){
        if (isEmpty()){
            head = input;
            tail = input;
        }
        else {
            tail.next = input;
            tail = input;
        } size++;
    }
    void removeFirst() {
        if(isEmpty()){System.out.println("List is empty");}
        else{head = head.next;}
        size--;
    }
    void removeLast() {
        if(isEmpty()){System.out.println("List is empty");}
        else{
            Node temp = head;
            while(temp.next!=tail){
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
        size--;
    }
    void removeAtIndex(int index) {
        if(isEmpty()){System.out.println("List is empty");}
        else if(index==0){
            removeFirst();
        }
        else if(index == size-1){
            removeLast();}
        else{
            Node temp = head;
            for(int i=0;i<index;i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }
    }
    public void addAtIndex(int index) {
        Node newNode = new Node();
        if(index==0){
            addFirst(new Node());
            return;
        }
        else if(index==size-1){
            addLast(new Node());
            return;
        }
        else{
            Node temp = head;
            for(int i=0; i<index-1; i++){
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            size++;
        }
    }
    public int indexOf(Object data) {
        Node temp = head;
        int index = 0;
        while(temp!=null){
            if(data==null) {
                if (temp.data == null) {
                    return index;
                }
            }
            else if(data.equals(temp.data)) {
                return index;
            }
            temp = temp.next;
            index++;
        }
        return -1;
    }
    public Object get(int index) {
        Node temp = head;
        for(int i=0; i<index; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    public static void main(String[] args)
    {
        SLL list = new SLL();
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addFirst(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addFirst(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addLast(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        System.out.println("head : " + list.head.next);
        //list.removeFirst();
        //list.removeLast();
        //list.removeAtIndex(2);
        list.addAtIndex(1);
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        System.out.println("head : " + list.head.next);
        list.head.data = "Hello";
        System.out.println(list.indexOf("Hello"));
        System.out.println(list.get(0));
    }
}