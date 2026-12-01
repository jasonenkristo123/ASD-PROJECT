import java.util.Random;
import java.util.Scanner;

public class BinaryBubble {

    public static void bubbleSort(int[] data) {
        int panjang = data.length;
        for (int i = 0; i < panjang - 1; i++) {
            for (int j = 0; j < panjang - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int sementara = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = sementara;
                }
            }
        }
    }

    public static int binarySearch(int[] data, int target) {
        int kiri = 0;
        int kanan = data.length - 1;

        while (kiri <= kanan) {
            int tengah = kiri + (kanan - kiri) / 2;
            if (data[tengah] == target) {
                return tengah;
            } else if (data[tengah] < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }
        return -1;
    }

    public static void printArray(int[] data) {
        System.out.println("\n=== Isi Array (Sudah Di-sort) ===");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("[%d]=%d", i, data[i]);
            if (i < data.length - 1) {
                System.out.print((i + 1) % 10 == 0 ? "\n" : ", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random random = new Random();
        boolean programBerjalan = true;

        while (programBerjalan) {
            System.out.println("\n=== Program Bubble Sort & Binary Search ===");
            System.out.println("1. Generate angka random");
            System.out.println("2. Input angka sendiri");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu (0-2): ");
            int pilihanMenu = input.nextInt();

            int[] data;
            if (pilihanMenu == 1) {
                System.out.print("Mau berapa angka random? ");
                int jumlahAngka = input.nextInt();
                while (jumlahAngka <= 0) {
                    System.out.print("Jumlah harus lebih dari 0. Masukkan lagi: ");
                    jumlahAngka = input.nextInt();
                }

                data = new int[jumlahAngka];
                for (int i = 0; i < jumlahAngka; i++) {
                    data[i] = random.nextInt(1000) + 1;
                }
            } else if (pilihanMenu == 2) {
                data = new int[0];
                String lanjutInput;
                do {
                    System.out.print("Masukkan angka: ");
                    int angka = input.nextInt();

                    int[] arraySementara = new int[data.length + 1];
                    for (int i = 0; i < data.length; i++) {
                        arraySementara[i] = data[i];
                    }
                    arraySementara[data.length] = angka;
                    data = arraySementara;

                    System.out.print("Mau input lagi? (y/n): ");
                    lanjutInput = input.next();
                } while (lanjutInput.equalsIgnoreCase("y"));
            } else if (pilihanMenu == 0) {
                System.out.println("Program selesai.");
                break;
            } else {
                System.out.println("Pilihan tidak tersedia.");
                continue;
            }

            bubbleSort(data);
            System.out.println("\nArray dengan " + data.length + " elemen berhasil di-sort menggunakan Bubble Sort.");

            boolean menuAksiBerjalan = true;
            while (menuAksiBerjalan) {
                System.out.println("\n--- Menu Aksi ---");
                System.out.println("1. Cari angka (Binary Search)");
                System.out.println("2. Lihat array yang sudah di-sort");
                System.out.println("3. Buat array baru");
                System.out.println("0. Keluar");
                System.out.print("Pilih aksi (0-3): ");
                int pilihanAksi = input.nextInt();

                if (pilihanAksi == 1) {
                    System.out.print("Masukkan angka yang ingin dicari: ");
                    int angkaDicari = input.nextInt();
                    int indexHasil = binarySearch(data, angkaDicari);
                    if (indexHasil != -1) {
                        System.out.println("Angka " + angkaDicari + " ditemukan pada index ke-" + indexHasil + ".");
                    } else {
                        System.out.println("Angka " + angkaDicari + " tidak ditemukan dalam array.");
                    }
                } else if (pilihanAksi == 2) {
                    printArray(data);
                } else if (pilihanAksi == 3) {
                    menuAksiBerjalan = false;
                } else if (pilihanAksi == 0) {
                    System.out.println("Program selesai.");
                    menuAksiBerjalan = false;
                    programBerjalan = false;
                } else {
                    System.out.println("Pilihan aksi tidak tersedia.");
                }
            }
        }

        input.close();
    }
}
