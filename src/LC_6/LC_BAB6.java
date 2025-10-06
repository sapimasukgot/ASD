package LC_6;
import java.util.Scanner;

public class LC_BAB6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlahProses = input.nextInt();
        int lama = input.nextInt();
        SchedulerRoundRobin sr = new SchedulerRoundRobin(lama);

        for (int i = 0; i < jumlahProses; i++) {
            String[] proses = input.nextLine().split(" ");
            if(proses.length < 3){
                System.out.println("Format salah, ulangi input proses.");
                i--;
                continue;
            }
            String id = proses[0];
            String nama = proses[1];
            int waktuproses = Integer.parseInt(proses[2]);
            sr.tambahProses(new Proses(id, nama, waktuproses));
        }

        System.out.println("Kondisi Awal:");
        sr.cetakStatusProses();
        System.out.println();

        int siklus = 1;
        while (!sr.apakahSelesai()){
            System.out.printf("----- Siklus ke-%d -----\n", siklus);
            sr.jalankanSiklus();
            sr.cetakStatusProses();
            System.out.println();
            siklus++;
        }
    }
}

class Proses {
    String idProses;
    String namaProses;
    int waktuEksekusiProses;
    Proses sebelum, setelah;

    public Proses(String idProses, String namaProses, int waktuEksekusiProses) {
        this.idProses = idProses;
        this.namaProses = namaProses;
        this.waktuEksekusiProses = waktuEksekusiProses;
        this.sebelum = null;
        this.setelah = null;
    }
}

class SchedulerRoundRobin {
    int quantumTime;
    Proses skrg;
    int size;

    public SchedulerRoundRobin(int quantumTime) {
        this.size = 0;
        this.quantumTime = quantumTime;
        this.skrg = null;
    }

    boolean apakahSelesai(){
        return skrg == null;
    }

    void tambahProses(Proses proses) {
        if(size == 0){
            skrg = proses;
            skrg.sebelum = skrg;
            skrg.setelah = skrg;
        } else {
            Proses temp = skrg.sebelum;
            temp.setelah = proses;
            proses.sebelum = temp;
            proses.setelah = skrg;
            skrg.sebelum = proses;
        }
        size++;
    }

    void jalankanSiklus(){
        if(apakahSelesai()){
            return;
        }
        Proses prosesDijalankan = skrg;
        prosesDijalankan.waktuEksekusiProses -= quantumTime;

        skrg = skrg.setelah;

        if(prosesDijalankan.waktuEksekusiProses <= 0){
            System.out.printf("Proses %s (%s) telah selesai.\n", prosesDijalankan.idProses, prosesDijalankan.namaProses);
            hapusProses(prosesDijalankan);
        }
    }

    void hapusProses(Proses proses) {
        if(size == 1){
            skrg = null;
        } else {
            proses.sebelum.setelah = proses.setelah;
            proses.setelah.sebelum = proses.sebelum;
        }
        size--;
    }

    void cetakStatusProses(){
        if (apakahSelesai()) {
            System.out.println("Tidak ada proses tersisa.");
            return;
        }
        Proses temp = this.skrg;
        for(int i = 0; i < size; i++){
            System.out.printf("-> Proses %s (%s), Sisa Waktu: %d",temp.idProses,temp.namaProses,temp.waktuEksekusiProses);
            if(temp == skrg) {
                System.out.print(" (CURRENT)");
            }
            System.out.println();
            temp = temp.setelah;
        }
    }
}