package Bab_3;
import java.util.Arrays;
public class Main {
    public static void main(String[] args)  {
        //percobaan 1
//        int [] anArray;
//        anArray = new int[15];
//        anArray[0] = 10;
//        anArray[1] = 20;
//        anArray[2] = 30;
//        anArray[3] = 40;
//        anArray[4] = 50;
//        anArray[5] = 60;
//        anArray[6] = 70;
//        anArray[7] = 80;
//        anArray[8] = 90;
//        anArray[9] = 100;
//
//        System.out.println("Index Element 0: " + anArray[0]);
//        System.out.println("Index Element 1: " + anArray[1]);
//        System.out.println("Index Element 2: " + anArray[2]);
//        System.out.println("Index Element 3: " + anArray[3]);
//        System.out.println("Index Element 4: " + anArray[4]);
//        System.out.println("Index Element 5: " + anArray[5]);
//        System.out.println("Index Element 6: " + anArray[6]);
//        System.out.println("Index Element 7: " + anArray[7]);
//        System.out.println("Index Element 8: " + anArray[8]);
//        System.out.println("Index Element 9: " + anArray[9]);
//        for (int i = 10; i < anArray.length; i++) {
//            System.out.println(anArray[i]);
//        }

        //percobaan 2
//        int array[] = { 2, 5, -2, 6, -3, 8, 0, -7, -9, 4 };
//        Arrays.sort(array);
//        printArray("Sorted array", array);
//        int index = Arrays.binarySearch(array, 1);
//        System.out.println("Didn't find 1 @ " + index);
//        int newIndex = -index - 1;
//        array = insertElement(array, 1, newIndex);
//        printArray("With 1 added", array);
//    }
//
//    private static void printArray(String message, int array[]) {
//        System.out.println(message + ": [length: " + array.length + "]");
//        for (int i = 0; i < array.length; i++) {
//            if (i != 0){
//                System.out.print(", ");
//            }
//            System.out.print(array[i]);
//        }
//        System.out.println();
//    }
//
//    private static int[] insertElement(int original[],int element, int index) {
//        int length = original.length;
//        int destination[] = new int[length + 1];
//        System.arraycopy(original, 0, destination, 0, index);
//        destination[index] = element;
//        System.arraycopy(original, index, destination, index + 1, length - index);
//        return destination;
//    }
//}

        //percobaan 3
//        int[] array = {1,2,3,4,5,6};
//        int[] array1 = {1,2,3,4,5,6};
//        int[] array2 = {1,2,3,4};
//        System.out.println("Variabel array = array1?" +Arrays.equals(array, array1));
//        System.out.println("Variabel array = array2?" +Arrays.equals(array, array2));
//        System.out.println("Variabel array1 = array2?" +Arrays.equals(array1, array2));
//    }
//}

        //percobaan 4
//        int[][] a2 = new int[10][5];
//        for (int i = 0; i < a2.length; i++) {
//            for (int j = 0; j < a2[i].length; j++) {
//                a2[i][j] = i;
//                System.out.print(" " + a2[i][j]);
//            }
//            System.out.println("");
//        }
//    }
//}

        //percobaan 5
        String[][] data = {{"Halo","Saya","Sedang","Lapar"},{"Saat","Saya","Sedang","Mengerjakan"},{"Laprak","ASD","Ini","Hehe"}};
        System.out.println("Dimension 1: " + data.length);
        System.out.println("Dimension 2: " + data[0].length);
    }
}


//latihan
//        int[] array = {30, 87, 90, 3, 1, 50, 23, 4, 25, 23, 40, 35, 47, 2, 33};
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.print(array[i] + " ");
//        }
//    }
