import java.util.Scanner;

public class Soal2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dim1 = input.nextInt();
        int dim2 = input.nextInt();
        int[][] mat1 = new int[dim1][dim2];

        for (int i = 0; i < dim1; i++) {
            for (int j = 0; j < dim2; j++) {
                mat1[i][j] = input.nextInt();
            }
        }

        int baris = mat1.length;
        int kolom = mat1[0].length;
        int[] matBaru = new int[baris * kolom];

        int index = 0;
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                matBaru[index++] = mat1[i][j];
            }
        }

        int jumlah = input.nextInt();
        for (int i = 0; i < jumlah; i++) {
            int indeks = input.nextInt();
            int operasiIndeks = input.nextInt();

            int elementToMove = matBaru[indeks];

            if (indeks < operasiIndeks) {
                for (int j = indeks; j < operasiIndeks; j++) {
                    matBaru[j] = matBaru[j + 1];
                }
            } else {
                for (int j = indeks; j > operasiIndeks; j--) {
                    matBaru[j] = matBaru[j - 1];
                }
            }

            matBaru[operasiIndeks] = elementToMove;
        }

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                int idx = i * kolom + j;
                System.out.print(matBaru[idx] + " ");
            }
            System.out.println();
        }
    }
}