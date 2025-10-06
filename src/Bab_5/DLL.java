package Bab_5;

public class DLL {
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
        else
        {
            input.next = head;
            head.prev = input;
            head = input;
        } size++;
    }

    void addLast(Node input){
        if (isEmpty()){
            head = input;
            tail = input;
        }
        else
        {
            input.prev = tail;
            tail.next = input;
            tail = input;
        } size++;
    }
    void removeFirst(){
        if (isEmpty()){
            head=null;
        }
        else{
            if(head==tail){
                head=tail=null;
            }
            else{
                head.next.prev = null;
                head=head.next;
            }
            size--;
        }
    }
    void removeLast(){
        if (isEmpty()){
            head=null;
        }
        else{
            if(head==tail){
                head=tail=null;
            }
            else{
                tail.prev.next = null;
                tail=tail.prev;
            }
            size--;
        }
    }
    void removeAtIndex(int index){
        if (isEmpty()){
            head=null;
        }
        if(index==0){
            removeFirst();
            return;
        }
        if(index==size-1){
            removeLast();
            return;
        }
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        temp.prev.next = temp.next;
        temp.next.prev=temp.prev;
        size--;
    }
    void insertAtIndex(int index, Node input){
        if (isEmpty()){
            head=input;
        }
        if(index==0){
            addFirst(input);
        }
        if(index==size){
            addLast(input);
        }
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        Node baru = temp.next;
       input.next = baru;
       input.prev = temp;
       temp.next = input;
       baru.prev = input;
       size++;
    }
    int indexOf(Object input){
        Node temp=head;
        int index=0;
        while(temp!=null){
            if(temp==input){
                if(temp.data==null){
                    return index;
                }
            }
            else{
                if(input.equals(temp.data)){
                    return index;
                }
            }
            temp=temp.next;
            index++;
        }
        return -1;
    }
    boolean get(Object data){
        return indexOf(data)!=-1;
    }
    public static void main(String[] args) {
     DLL list = new DLL();
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addLast(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addLast(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
        list.addLast(new Node());
        System.out.println("head : " + list.head);
        System.out.println("tail : " + list.tail);
//        list.removeAtIndex(0);
//        System.out.println("head : " + list.head);
//        System.out.println("tail : " + list.tail);
        list.insertAtIndex(1,new Node());
        System.out.println("head 2 : " + list.head.next.next);
        System.out.println("tail : " + list.tail);
        list.head.data="A";
        System.out.println(list.indexOf("A"));
        System.out.println(list.get("A"));
    }
}