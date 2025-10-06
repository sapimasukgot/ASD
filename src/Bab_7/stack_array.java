package Bab_7;

import java.util.Scanner;

public class stack_array {
    Scanner masuk = new Scanner(System.in);
    final int MAX_SIZE = 10;
    int choice;
    char[] arr_stack = new char[MAX_SIZE];
    int count = 0;
    int keluar = 0;

    public void push(char item) {
        if (count == MAX_SIZE) {
            System.out.print("\n# Stack Penuh");
        } else {
            arr_stack[count] = item;
            count++;
        }
    }
    public void pop() {
        if (count == 0) {
            System.out.print("\n## Stack kosong");
        } else {
            char hapus = arr_stack[count - 1];
            count--;
        }
    }

    public void printAll() {
        System.out.print("\n## Stack Size : " + count);
        if (count == 0) {
            System.out.print("\n## (Stack kosong)");
        } else {
            for (int i = count - 1; i >= 0; i--) {
                System.out.print("\n## No Urut/index : " + i + ", Value : " + arr_stack[i]);
            }
        }
    }

    public void menu() {
        System.out.print("\n\nMasukkan operasi (1:push, 2:pop, 3:print, lainnya:keluar) : ");
        String choiceInput = masuk.next();
        choice = choiceInput.charAt(0) - '0';

        switch (choice) {
            case 1:
                System.out.print("\nMasukkan huruf yang akan di-push : ");
                char item2 = masuk.next().charAt(0);
                push(item2);
                break;
            case 2:
                pop();
                break;
            case 3:
                printAll();
                break;
            default:
                System.out.print("\nKeluar dari program...");
                keluar = 1;
                break;
        }
    }
    public static void main(String[] args) {
        stack_array s = new stack_array();
        do {
            s.menu();
        } while (s.keluar == 0);
    }
}
