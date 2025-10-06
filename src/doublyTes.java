class doubly {
        doublyNode head,tail;
        int size;
        public doubly(){
            this.makeEmpty();
        }
        public void makeEmpty(){
            head=tail=null;
        }
        public int size(){
            return size;
        }
        public boolean isEmpty(){
            return size==0;
        }
        public void addFirst(Object data){
            doublyNode newNode=new doublyNode(data);
            if(isEmpty()){
                head=tail=newNode;
            }
            else{
                newNode.next=head;
                head.prev=newNode;
                head=newNode;
            }
            size++;
        }
    public void addLast(Object data){
        doublyNode newNode=new doublyNode(data);
        if(isEmpty()){
            head=tail=newNode;
        }
        else{
            newNode.prev=tail;
            tail.next=newNode;
            tail= newNode;
        }
        size++;
    }
        public void removeFirst(){
            if(isEmpty()){
                System.out.println("List is empty");
            }
            else{
                if(head==tail){
                    head=tail=null;
                }
                else{
                    head.next.prev=null;
                    head=head.next;
                }
            }
            size--;
        }
    public void removeLast(){
        if(isEmpty()){
            System.out.println("List is empty");
        }
        else{
            if(head==tail){
                head=tail=null;
            }
            else{
                tail.prev.next=null;
                tail=tail.prev;
            }
            size--;
        }

    }
    public void insertAt(int index, Object data){
            doublyNode newNode=new doublyNode(data);
            doublyNode current=head;
            int count=0;
            if(index == 0) {
                addFirst(data);
                return;
            }
            else if(index == size) {
                addLast(data);
                return;
            }
            else{
               for(int i =0;i<index-1;i++){
                   current=current.next;
                }
            }

            newNode.next=current.next;
            newNode.prev=current;
            if(current.next!=null){
                current.next.prev=newNode;
            }
            current.next=newNode;
            size++;
    }
    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (index == 0) {
            removeFirst();
            return;
        }

        if (index == size - 1) {
            removeLast();
            return;
        }

        doublyNode current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;

        current.next = null;
        current.prev = null;

        size--;
    }
    public Object get(int index){
            doublyNode current=head;
            for(int i =0;i<index;i++){
                current=current.next;
            }
            return current.data;
    }
    public int indexOf(Object data){
            doublyNode current=head;
            int index=0;
            while(current!=null){
                if(data==null){
                    if(current.data==null){
                        return index;
                    }
                }
                else{
                    if(data.equals(current.data)){
                        return index;
                    }
                }
                current=current.next;
                index++;
            }
            return -1;
    }
    public boolean contains(Object data){ return indexOf(data)!=-1;}

    public void removeAtKey(Object key){
            if(!isEmpty()){
                doublyNode temp=head;
                while(temp!=null){
                    if(temp.data.equals(key)){
                        if(temp == head){
                            removeFirst();
                        }
                        else if(temp == tail){
                            removeLast();
                        }
                        else{
                            temp.prev.next=temp.next;
                            temp.next.prev=temp.prev;
                            size--;
                        }
                    }
                    temp=temp.next;
                }
    }else{
        System.err.println("Empty doubly");
    }
    }
        public void addAfterKey(Object key, Object data){
            if(!isEmpty()){
                doublyNode temp=head;
                while(temp!=null){
                    if(temp.data.equals(key)){
                        if(temp == tail){
                            this.addLast(data);}
                        else{doublyNode temp2 = new doublyNode(data);
                        temp2.prev=temp;
                        temp2.next=temp.next;
                        temp.next.prev=temp2;
                        temp.next=temp2;
                        size++;}
                    }
                    temp = temp.next;
                }
            }else{
                System.err.println("Empty doubly");
            }
        }
        public void printHead(){
            doublyNode cur=head;
            while(cur!=null){
                System.out.print(cur.data+" ");
                cur=cur.next;
            }
            System.out.println();
        }
        public void printTail(){
        doublyNode cur=tail;
        while(cur!=null){
            System.out.print(cur.data+" ");
            cur=cur.prev;
        }
        System.out.println();
    }
}
class doublyNode{
    Object data;
    doublyNode next;
    doublyNode prev;

    public doublyNode(){

    }
    public doublyNode(Object data){
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
public class doublyTes{
    public static void main(String[] args) {
        doubly x =new doubly();
        x.insertAt(0,1);
        x.insertAt(1,2);
        x.insertAt(2,3);
        x.insertAt(0,4);
        x.insertAt(2,5);
        x.removeAt(2);
        x.removeAt(3);
        //System.out.println(x.get(2));
        //System.out.println(x.indexOf(4));
        System.out.println(x.contains(4));
        x.printHead();
    }
}
