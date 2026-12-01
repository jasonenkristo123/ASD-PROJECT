import java.util.Random;
import java.util.Scanner;

public class SelectionSort {
    static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        int[] data = new int[0];

        System.out.println("Pilih metode input data:");
        System.out.println("1. Random Input");
        System.out.println("2. User Input");
        System.out.print("Pilihan: ");
        int pilihanInput = in.nextInt();

        if (pilihanInput == 1) {
            System.out.print("Masukkan jumlah data: ");
            int n = in.nextInt();
            data = new int[n];
            for (int i = 0; i < n; i++) {
                data[i] = rand.nextInt(100) + 1;
            }
        } else if (pilihanInput == 2) {
            System.out.println("Masukkan angka (ketik 'selesai' untuk berhenti):");
            int[] temp = new int[1000];
            int count = 0;
            while (in.hasNext()) {
                if (in.hasNextInt()) {
                    temp[count++] = in.nextInt();
                } else {
                    String input = in.next();
                    if (input.equalsIgnoreCase("selesai")) {
                        break;
                    }
                }
            }
            data = new int[count];
            for (int i = 0; i < count; i++) {
                data[i] = temp[i];
            }
        }

        System.out.print("\nData awal: ");
        printArray(data);

        System.out.print("\nLakukan sorting dengan Selection Sort? (y/n): ");
        String jawab = in.next();

        if (jawab.equalsIgnoreCase("y")) {
            selectionSort(data);
            System.out.print("Data setelah Selection Sort: ");
            printArray(data);
        }

        in.close();
    }
}