import java.util.Scanner;

public class y {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
//        int a = input.nextInt();
//        int [] b = new int[a];
//
//        for (int i = 0; i < a; i++) {
//            b[i] = input.nextInt();
//        }
//        int c = 0;
//        for (int i = 0; i < a; i++) {
//            c+=b[i];
//        }
//        System.out.println(c);

//        int a = input.nextInt();
//        int b = 0;
//        int [] ba = new int[a];
//        int [] ca = new int[a];
//
//        for (int i = 0; i < a; i++) {
//            ba[i] = input.nextInt();
//        }
//        for (int i = 0; i < a; i++) {
//          b=ba[i];
//            System.out.println(ba[b]);
//        }
        Scanner inp= new Scanner(System.in);
        int jumlah = inp.nextInt();
        int [] angka = new int [jumlah];
        for(int i=0; i< jumlah;i++){
            angka[i] = inp.nextInt();
        }
        for(int i=0; i< jumlah;i++){
            for(int j=0; j<jumlah-1;j++){
                if(angka[j]>angka[j+1]){
                    int temp = angka[j];
                    angka[j] = angka[j+1];
                    angka[j+1] = temp;
                }
            }
        }
        for(int i=0; i< jumlah;i++){
            System.out.print(angka[i]+" ");
        }
        System.out.println();
        int rata2= 0;
        for(int i=0; i< jumlah;i++) {
            rata2 += angka[i];
        }
        double rata =(double) rata2/jumlah;
        System.out.printf("%.2f\n", rata);
        for(int i=jumlah-1; i>-1;i--){
            if(jumlah==1){
                System.out.print(angka[i]);
                System.out.print(" ");
                System.out.print(angka[i]);
            }
            else if(i==0||i==jumlah-1){
                System.out.print(angka[i]+" ");
            }
        }
        System.out.println();
        int count =0;
        for(int i=0; i<jumlah;i++){
            if(angka[i]%2!=0){
                System.out.print(angka[i]+" ");
                count++;
            }
        }
        if(count==0){
            System.out.print("None");
        }
        System.out.println();
        int count2 =0;
        for (int a = 0; a < angka.length; a++) {
            boolean isPrime = true;
            if (angka[a] <= 1) continue;

            for (int i = 2; i * i <= angka[a]; i++) {
                if (angka[a] % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(angka[a] + " ");
                count2++;
            }
        }
        if(count2==0){
            System.out.print("None");
        }



    }
}