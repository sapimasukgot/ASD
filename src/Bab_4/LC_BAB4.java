package Bab_4;
import java.util.Scanner;

public class LC_BAB4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinkedListAntrean l = new LinkedListAntrean();

        while (input.hasNextLine()) {
            String line = input.nextLine();
            String[] token = line.split(" ");
            String word = token[0].toUpperCase();

            switch (word) {
                case "TAMBAH":
                        String id = token[1];
                        String nama = token[2].replace("_", " ");
                        String penyakit = token[3].replace("_", " ");
                        int prioritas = Integer.parseInt(token[4]);
                        Pasien newPasien = new Pasien(id, nama, penyakit, prioritas);
                        l.tambahPasien(newPasien);
                    break;
                case "CETAK":
                    l.cetakAntrean();
                    break;
                case "HAPUS":
                    String idUntukDihapus = token[1];
                    if (l.isEmpty()) {
                        System.out.println("Antrean sudah kosong.");
                    } else {
                        boolean berhasil = l.hapusPasienById(idUntukDihapus);
                        if (berhasil) {
                            System.out.println("Pasien dengan ID " + idUntukDihapus + " telah dihapus dari antrean.");
                        } else {
                            System.out.println("Pasien dengan ID " + idUntukDihapus + " tidak ditemukan.");
                        }
                    }
                    break;
                case "PANGGIL":
                    Pasien panggil = l.panggilPasien();
                    if (panggil == null) {
                        System.out.println("Antrean kosong. Tidak ada pasien untuk dipanggil.");
                    } else {
                        System.out.println("Pasien berikutnya: ID: " + panggil.idPasien + ", Nama: " + panggil.namaPasien +
                                ", Penyakit: " + panggil.penyakit + ", Prioritas: " + panggil.levelPrioritas);
                    }
                    break;
                case "KELUAR":
                    System.out.println("Sistem manajemen antrean ditutup. Terima kasih.");
                    input.close();
                    return;
            }
        }
        input.close();
    }

    static class Pasien {
        String idPasien;
        String namaPasien;
        String penyakit;
        int levelPrioritas;

        public Pasien(String idPasien, String namaPasien, String penyakit, int levelPrioritas) {
            this.idPasien = idPasien;
            this.namaPasien = namaPasien;
            this.penyakit = penyakit;
            this.levelPrioritas = levelPrioritas;
        }

        public String getPrioritasString() {
            switch (this.levelPrioritas) {
                case 1: return "Gawat";
                case 2: return "Cukup Gawat";
                case 3: return "Tidak Gawat";
                default: return "Tidak Diketahui";
            }
        }
    }

    static class LinkedListAntrean {
        class Node {
            Pasien data;
            Node next;
            public Node(Pasien data) { this.data = data; }
        }

        Node head, tail;
        int size = 0;

        public boolean isEmpty() {
            return size == 0;
        }

        public void tambahPasien(Pasien dataPasien) {
            Node newNode = new Node(dataPasien);
            if (isEmpty() || dataPasien.levelPrioritas < head.data.levelPrioritas) {
                newNode.next = head;
                head = newNode;
                if (tail == null) {
                    tail = head;
                }
            } else {
                Node current = head;
                while (current.next != null && current.next.data.levelPrioritas <= dataPasien.levelPrioritas) {
                    current = current.next;
                }
                newNode.next = current.next;
                current.next = newNode;
                if (newNode.next == null) {
                    tail = newNode;
                }
            }
            size++;
        }

        public Pasien panggilPasien() {
            if (isEmpty()) {
                return null;
            }
            Pasien dataPasien = head.data;
            head = head.next;
            size--;
            if (isEmpty()) {
                tail = null;
            }
            return dataPasien;
        }

        public boolean hapusPasienById(String idPasien) {
            if (isEmpty()) return false;

            if (head.data.idPasien.equals(idPasien)) {
                panggilPasien();
                return true;
            }

            Node current = head;
            while (current.next != null && !current.next.data.idPasien.equals(idPasien)) {
                current = current.next;
            }

            if (current.next != null) {
                if (current.next == tail) {
                    tail = current;
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            return false;
        }

        public void cetakAntrean() {
            System.out.println("========================================");
            System.out.println("      DAFTAR ANTRIAN PASIEN UGD");
            System.out.println("========================================");

            if (isEmpty()) {
                System.out.println("Antrean kosong.");
            } else {
                System.out.println("Total Pasien: " + size + "\n");
                Node temp = head;
                int i = 1;
                while (temp != null) {
                    Pasien p = temp.data;
                    System.out.printf("%d. ID: %s, Nama: %s, Penyakit: %s, Prioritas: %d (%s)\n",
                            i, p.idPasien, p.namaPasien, p.penyakit, p.levelPrioritas, p.getPrioritasString());
                    temp = temp.next;
                    i++;
                }
            }
            System.out.println("========================================");
        }
    }
}