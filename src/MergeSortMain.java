import java.util.Random;
import java.util.Scanner;

public class MergeSortMain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] data = null;

        System.out.println("1. Random Input\n2. User Input");
        System.out.print("Pilih mode input: ");
        int mode = in.nextInt();

        switch (mode) {
            case 1:
                System.out.print("Jumlah data random: ");
                int n = in.nextInt();
                data = new int[n];
                Random rand = new Random();
                for (int i = 0; i < n; i++) {
                    data[i] = rand.nextInt(100);
                }
                break;

            case 2:
                int[] temp = new int[1000];
                int count = 0;
                System.out.println("Masukkan angka (ketik 'selesai' untuk berhenti):");
                while (in.hasNext()) {
                    if (in.hasNextInt()) {
                        temp[count++] = in.nextInt();
                    } else {
                        String teks = in.next();
                        if (teks.equalsIgnoreCase("selesai")) break;
                    }
                }
                data = new int[count];
                for (int i = 0; i < count; i++) {
                    data[i] = temp[i];
                }
                break;

            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }

        System.out.print("Data awal: ");
        cetakArray(data);
        mergeSort(data, 0, data.length - 1);
        System.out.print("Hasil Merge Sort: ");
        cetakArray(data);
    }

    public static void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;

        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int[] L = new int[mid - left + 1];
        int[] R = new int[right - mid];

        for (int i = 0; i < L.length; i++) L[i] = arr[left + i];
        for (int j = 0; j < R.length; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < L.length && j < R.length) {
            arr[k++] = (L[i] <= R[j]) ? L[i++] : R[j++];
        }
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
    }

    public static void cetakArray(int[] arr) {
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}