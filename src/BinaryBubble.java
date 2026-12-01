import java.util.Random;
import java.util.Scanner;

public class BinaryBubble {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void printArray(int[] arr) {
        System.out.println("\n=== Isi Array (Sudah Di-sort) ===");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("[%d]=%d", i, arr[i]);
            if (i < arr.length - 1) {
                System.out.print((i + 1) % 10 == 0 ? "\n" : ", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean running = true;

        while (running) {
            System.out.println("\n=== Program Bubble Sort & Binary Search ===");
            System.out.println("1. Generate angka random");
            System.out.println("2. Input angka sendiri");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-2): ");
            int menu = scanner.nextInt();

            int[] data;
            if (menu == 1) {
                System.out.print("Mau berapa angka random? ");
                int count = scanner.nextInt();
                while (count <= 0) {
                    System.out.print("Jumlah harus lebih dari 0. Masukkan lagi: ");
                    count = scanner.nextInt();
                }

                data = new int[count];
                for (int i = 0; i < count; i++) {
                    data[i] = random.nextInt(1000) + 1;
                }
            } else if (menu == 2) {
                data = new int[0];
                String lanjut;
                do {
                    System.out.print("Masukkan angka: ");
                    int angka = scanner.nextInt();

                    int[] temp = new int[data.length + 1];
                    for (int i = 0; i < data.length; i++) {
                        temp[i] = data[i];
                    }
                    temp[data.length] = angka;
                    data = temp;

                    System.out.print("Mau input lagi? (y/n): ");
                    lanjut = scanner.next();
                } while (lanjut.equalsIgnoreCase("y"));
            } else if (menu == 0) {
                System.out.println("Program selesai.");
                break;
            } else {
                System.out.println("Pilihan tidak tersedia.");
                continue;
            }

            bubbleSort(data);
            System.out.println("\nArray dengan " + data.length + " elemen berhasil di-sort menggunakan Bubble Sort.");

            boolean inActionMenu = true;
            while (inActionMenu) {
                System.out.println("\n--- Menu Aksi ---");
                System.out.println("1. Cari angka (Binary Search)");
                System.out.println("2. Lihat array yang sudah di-sort");
                System.out.println("3. Buat array baru");
                System.out.println("0. Keluar");
                System.out.print("Pilih aksi (0-3): ");
                int aksi = scanner.nextInt();

                if (aksi == 1) {
                    System.out.print("Masukkan angka yang ingin dicari: ");
                    int target = scanner.nextInt();
                    int index = binarySearch(data, target);
                    if (index != -1) {
                        System.out.println("Angka " + target + " ditemukan pada index ke-" + index + ".");
                    } else {
                        System.out.println("Angka " + target + " tidak ditemukan dalam array.");
                    }
                } else if (aksi == 2) {
                    printArray(data);
                } else if (aksi == 3) {
                    inActionMenu = false;
                } else if (aksi == 0) {
                    System.out.println("Program selesai.");
                    inActionMenu = false;
                    running = false;
                } else {
                    System.out.println("Pilihan aksi tidak tersedia.");
                }
            }
        }

        scanner.close();
    }
}
