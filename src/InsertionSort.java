    import java.util.Arrays;
    import java.util.Random;
    import java.util.Scanner;

    public class InsertionSort {
        public static void insertionSort(int[] arr) {
            if (arr == null || arr.length <= 1) {
                return;
            }

            int n = arr.length;
            for (int i = 1; i < n; i++) {
                int temp = arr[i];
                int j = i - 1;

                while (j >= 0 && arr[j] > temp) {
                    arr[j + 1] = arr[j];
                    j--;
                }
                arr[j + 1] = temp;
            }
        }

        public static void printArray(int[] arr) {
            if (arr == null || arr.length == 0) {
                System.out.println("(kosong)");
                return;
            }

            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i < arr.length - 1) {
                    System.out.print((i + 1) % 15 == 0 ? "\n" : " ");
                }
            }
            System.out.println();
        }

        private static int readIntInRange(Scanner in, String prompt, int min, int max) {
            while (true) {
                System.out.print(prompt);
                if (!in.hasNext()) {
                    return -1;
                }
                if (in.hasNextInt()) {
                    int value = in.nextInt();
                    if (value >= min && value <= max) {
                        return value;
                    }
                    System.out.println("Input harus antara " + min + " sampai " + max + ".");
                } else {
                    System.out.println("Input tidak valid. Masukkan bilangan bulat.");
                    in.next();
                }
            }
        }

        private static int[] inputRandom(Scanner in, Random rand) {
            int n = readIntInRange(in, "Masukkan jumlah data: ", 1, Integer.MAX_VALUE);
            if (n == -1) {
                return new int[0];
            }
            int[] data = new int[n];
            for (int i = 0; i < n; i++) {
                data[i] = rand.nextInt(100) + 1;
            }
            return data;
        }

        private static int[] inputManual(Scanner in) {
            System.out.println("Masukkan angka (ketik 'selesai' untuk berhenti):");
            int[] temp = new int[16];
            int count = 0;

            while (in.hasNext()) {
                String raw = in.next();
                String token = raw.replaceAll("^[,()]+|[,()]+$", "");
                if (token.isEmpty()) {
                    continue;
                }

                if (token.equalsIgnoreCase("selesai")) {
                    if (count == 0) {
                        System.out.println("Belum ada data yang dimasukkan. Masukkan minimal 1 angka:");
                        continue;
                    }
                    break;
                }

                try {
                    int angka = Integer.parseInt(token);
                    if (count == temp.length) {
                        temp = Arrays.copyOf(temp, temp.length * 2);
                    }
                    temp[count++] = angka;
                } catch (NumberFormatException e) {
                    System.out.println("Input '" + raw + "' bukan angka. Masukkan angka atau ketik 'selesai'.");
                }
            }

            return Arrays.copyOf(temp, count);
        }

        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            Random rand = new Random();

            System.out.println("=== Program Insertion Sort ===");
            System.out.println("Pilih metode input data:");
            System.out.println("1. Random Input");
            System.out.println("2. User Input");
            int pilihanInput = readIntInRange(in, "Pilihan (1/2): ", 1, 2);
            if (pilihanInput == -1) {
                in.close();
                return;
            }

            int[] data = (pilihanInput == 1) ? inputRandom(in, rand) : inputManual(in);

            System.out.println("\nData awal:");
            printArray(data);

            while (true) {
                System.out.print("\nLakukan sorting dengan Insertion Sort? (y/n): ");
                if (!in.hasNext()) {
                    break;
                }
                String jawab = in.next();
                if (jawab.equalsIgnoreCase("y")) {
                    insertionSort(data);
                    System.out.println("\nData setelah Insertion Sort:");
                    printArray(data);
                    break;
                } else if (jawab.equalsIgnoreCase("n")) {
                    System.out.println("\nSorting dibatalkan. Data tetap:");
                    printArray(data);
                    break;
                } else {
                    System.out.println("Masukkan 'y' untuk ya atau 'n' untuk tidak.");
                }
            }

            in.close();
        }
    }
