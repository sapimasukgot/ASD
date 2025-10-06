class singly {
    SinglyNode head, tail;
    int size;

    public singly() {
        this.makeEmpty();
    }
    public void makeEmpty() {
        head = tail= null;
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size==0;
    }
    public void insertFirst(Object data) {
        SinglyNode newNode = new SinglyNode(data);
        if(isEmpty()) {
            head =tail= newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
    }
    public void insertLast(Object data) {
        SinglyNode newNode = new SinglyNode(data);
        if(isEmpty()) {
            head = tail= newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    public void removeFirst() {
        if(isEmpty()){System.out.println("List is empty");}
        else{head = head.next;}
        size--;
    }
    public void removeLast() {
        if(isEmpty()){System.out.println("List is empty");}
        else{
            SinglyNode temp = head;
            while(temp.next.next!=null){
                temp = temp.next;
            }
            temp.next = null;
        }
        size--;
    }
    public void insertAt(int index, Object data) {
        SinglyNode newNode = new SinglyNode(data);
        if(index==0){
            insertFirst(data);
            return;
        }
        else if(index==size){
            insertLast(data);
            return;
        }
        else{
            SinglyNode temp = head;
            for(int i=0; i<index-1; i++){
                temp = temp.next;
            }
            newNode.next = temp.next;
            temp.next = newNode;
            size++;
        }
    }
    public void addAfterKey(Object key, Object data) {
        if (isEmpty()) {return;}
        SinglyNode current = head;
        while (current != null) {
            if (current.data.equals(key)) {
                SinglyNode newNode = new SinglyNode(data);
                newNode.next = current.next;
                current.next = newNode;
                if (current == tail) {
                    tail = newNode;
                }
                size++;
                return;
            }
            current = current.next;
        }
    }
    public void removeAfterKey(Object key) {
        if (isEmpty()) {return;}
        SinglyNode current = head;
        while (current != null) {
            if (current.data.equals(key)) {
                SinglyNode hapusNode = current.next;
                if(hapusNode == null){return;}
                if(hapusNode.next == tail){tail=current;}
                current.next = hapusNode.next;
                size--;
                return;
            }
            current = current.next;
        }
    }
    public Object get(int index) {
        SinglyNode temp = head;
        for(int i=0; i<index; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    public int indexOf(Object data) {
        SinglyNode temp = head;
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
    public boolean contains(Object data) {
        return indexOf(data) != -1;
    }
    public void removeAt(int index) {
        SinglyNode temp = head;
        if(index==0){
            removeFirst();
            return;
        }
        else if(index==size){
            removeLast();
            return;
        }
        else{
            for(int i=0; i<index-1; i++){
                temp = temp.next;
            }
            temp.next = temp.next.next;
            size--;
        }
    }
    public void display() {
        if(isEmpty()){
            System.out.println("List is empty");
        }
        else{
            SinglyNode temp = head;
            for(int i=0; i<size; i++){
                System.out.print(temp.data+" ");
                temp = temp.next;
            }
            System.out.println();
        }
    }
}
class SinglyNode{
    Object data;
    SinglyNode next;

    public SinglyNode(Object d){
        this.data = d;
        this.next = null;
    }
}
class tes{
    public static void main(String[] args) {
        singly s = new singly();
        s.insertAt(0,1);
        s.insertAt(1,2);
        s.insertAt(2,3);
        s.insertAt(1,4);
        s.removeAt(2);
        s.removeAt(0);
        //System.out.println(s.get(1));
        System.out.println(s.indexOf(4));
        System.out.println(s.indexOf(2));

        s.display();


    }
}