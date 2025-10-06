import java.util.Scanner;

public class LCBAB_5 {
    public static void main(String[] args) {
        // Kerjakan disini
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        Playlist p = new Playlist();
        for (int i = 1; i <= N; i++) {
             p.addEnd(input.next());
        }
        int op = input.nextInt();
        for(int i = 1; i <= op; i++) {
           String operasion = input.next();
           switch(operasion) {
               case "PLAY":
                   p.play(input.nextInt());
                   break;
               case "NEXT":
                   p.next();
                   break;
               case "PREV":
                   p.prev();
                   break;
               case "SEARCH":
                   System.out.println(p.search(input.next()));
                   break;
               case "REMOVE":
                   p.removeAt(input.nextInt());
                   break;
               case "ADD_END":
                   p.addEnd(input.next());
                   break;
               case "ADD_AFTER":
                   p.addAfter(input.nextInt(),input.next());
                   break;
               case "PRINT":
                   p.print();
                   break;
               case "ADD_BEGIN":
                   p.addStart(input.next());
                   break;
           }
        }
    }

    // tambahkan method lain jika perlu
}

// Node tunggal untuk menyimpan lagu
class Node {
    String title;
    Node prev;
    Node next;
    // buat constructor jika perlu
    public Node(String title){
        this.title = title;
        this.prev = null;
        this.next = null;
    }
}

// Kelas Playlist (Doubly Linked List)
class Playlist {
    Node head;
    Node tail;
    Node current;
    int size = 0;

    int size(){
        return size;
    }
    boolean isEmpty(){
        return size ==0;
    }
    void addEnd(String title) {
        Node nambah = new Node(title);
        if (isEmpty()) {
            head = tail=  nambah;
            current = head;
        } else {
            tail.next = nambah;
            nambah.prev = tail;
            tail = nambah;
        }
        size++;
    }
    void addStart(String title) {
        Node nambah = new Node(title);
        if (isEmpty()) {
            head = tail =nambah;
            current = head;
        }
        else {
            nambah.next = head;
            head.prev = nambah;
            head = nambah;
        }
        size++;
    }
    void addAfter(int index, String title) {
        Node nambah = new Node(title);
        if (isEmpty()) {
            head = tail = nambah;
            current = head;
        }
        else {
                Node temp = head;
                for (int i = 0; i < index; i++) {
                    temp = temp.next;
                }
                nambah.next = temp.next;
                if(temp.next != null) {
                    temp.next.prev = nambah;
                }
                temp.next = nambah;
                nambah.prev = temp;
                size++;
        }
    }
    void removeAt( int index) {
        Node temp;
        if (isEmpty()) {
            return;
        }
        else{
           if(index == 0){
               temp = head;
               head = head.next;
               if(head != null){
                   head.prev = null;
               }
               else{
                   tail = null;
               }
           }
           else if(index == size - 1){
               temp = tail;
               tail = tail.prev;
               tail.next = null;
           }
           else{
               temp = head;
               for (int i = 0; i < index; i++) {
                   temp = temp.next;
               }
               temp.prev.next = temp.next;
               temp.next.prev = temp.prev;
           }
        }
        if(current == temp){
            if(temp.next != null){
                current = temp.next;
            }
            else{
                current = temp.prev;
            }
        }
        size--;
    }
    void play(int index){
        if (isEmpty()) {
            return;
        }
        else{
            Node temp = head;
            for (int i = 0; i < index; i++) {
                temp = temp.next;
            }
            current = temp;
        }
    }
    void next(){
        current = current.next;
    }
    void prev(){
        current = current.prev;
    }
    int search(String title){
    Node temp=head;
        int index=0;
        while(temp!=null){
            if(temp.title.equals(title)) {
                return index;
            }
            temp=temp.next;
            index++;
        }
        return -1;
    }
    void print(){
        Node temp = head;
        while(temp!=null) {
            if (temp == current) {
                System.out.print("*");
            }
            System.out.println(temp.title);
                temp = temp.next;
            }
        }
    }
    // tambahkan atribut dan method sesuai kebutuhan soal
    // misalnya: addEnd, addBegin, addAfter, removeAt, move, swap, play, next, prev, print