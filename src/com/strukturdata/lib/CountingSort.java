package com.strukturdata.lib;

/**
 * Implementasi algoritma Counting Sort untuk mengurutkan data dari terbesar ke terkecil
 * (Descending Order)
 *
 * Counting Sort adalah algoritma sorting yang efisien untuk mengurutkan data
 * dengan range nilai yang terbatas. Algoritma ini menghitung frekuensi kemunculan
 * setiap elemen, kemudian menggunakan informasi tersebut untuk menempatkan elemen
 * pada posisi yang tepat.
 *
 * @author Hanivan Rizky S
 */
public class CountingSort {

    private int[] data;
    private int comparisons;
    private int operations;
    private long startTime;
    private long endTime;
    private boolean enableLogging;

    /**
     * Constructor untuk inisialisasi data yang akan diurutkan
     *
     * @param data Array integer yang akan diurutkan
     */
    public CountingSort(int[] data) {
        this.data = data.clone(); // Clone untuk mempertahankan data original
        this.comparisons = 0;
        this.operations = 0;
        this.enableLogging = false;
    }

    /**
     * Mengaktifkan logging untuk melihat proses sorting
     *
     * @param enable true untuk mengaktifkan logging
     */
    public void setLogging(boolean enable) {
        this.enableLogging = enable;
    }

    /**
     * Method utama untuk melakukan sorting dengan Counting Sort
     * Algoritma ini bekerja dengan menghitung frekuensi setiap elemen
     */
    public void sort() {
        startTime = System.nanoTime();

        if (enableLogging) {
            System.out.println("\n   PROSES COUNTING SORT:");
            System.out.println("   " + "-".repeat(66));
            printArray("   Data Awal", data);
        }

        // Jika array kosong atau hanya 1 elemen
        if (data.length <= 1) {
            endTime = System.nanoTime();
            return;
        }

        // Cari nilai minimum dan maksimum dalam array
        int max = data[0];
        int min = data[0];

        if (enableLogging) {
            System.out.println("\n   Mencari Min dan Max:");
            System.out.println("     Initial: min=" + min + ", max=" + max);
        }

        for (int i = 1; i < data.length; i++) {
            comparisons++;
            if (enableLogging) {
                System.out.println("     Checking data[" + i + "]=" + data[i]);
            }
            if (data[i] > max) {
                max = data[i];
                if (enableLogging) {
                    System.out.println("     → New max: " + max);
                }
            }
            comparisons++;
            if (data[i] < min) {
                min = data[i];
                if (enableLogging) {
                    System.out.println("     → New min: " + min);
                }
            }
            operations++;
        }

        if (enableLogging) {
            System.out.println("\n   Step 1 - Menemukan Min dan Max:");
            System.out.println("     Min: " + min);
            System.out.println("     Max: " + max);
        }

        // Hitung range nilai
        int range = max - min + 1;

        if (enableLogging) {
            System.out.println("     Range: " + range);
        }

        // Buat array untuk counting
        int[] count = new int[range];
        int[] output = new int[data.length];

        // Hitung frekuensi setiap elemen
        for (int i = 0; i < data.length; i++) {
            count[data[i] - min]++;
            operations++;
        }

        if (enableLogging) {
            System.out.println("\n   Step 2 - Menghitung Frekuensi:");
            printCountArray(count, min);
        }

        // Modifikasi count array untuk descending order
        // Hitung posisi kumulatif dari belakang
        for (int i = range - 2; i >= 0; i--) {
            count[i] += count[i + 1];
            operations++;
        }

        if (enableLogging) {
            System.out.println("\n   Step 3 - Posisi Kumulatif (Descending):");
            printCountArray(count, min);
        }

        // Bangun output array (descending order)
        for (int i = data.length - 1; i >= 0; i--) {
            output[count[data[i] - min] - 1] = data[i];
            count[data[i] - min]--;
            operations++;
        }

        if (enableLogging) {
            System.out.println("\n   Step 4 - Membangun Output Array:");
            printArray("     Output", output);
        }

        // Copy output array ke data
        for (int i = 0; i < data.length; i++) {
            data[i] = output[i];
            operations++;
        }

        endTime = System.nanoTime();

        if (enableLogging) {
            printArray("   Data Akhir (Terurut)", data);
        }
    }

    /**
     * Helper method untuk mencetak array
     */
    private void printArray(String label, int[] arr) {
        System.out.print(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }

    /**
     * Helper method untuk mencetak count array dengan nilai
     */
    private void printCountArray(int[] count, int min) {
        System.out.print("     Count: {");
        boolean first = true;
        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0 || !first) {
                if (!first) System.out.print(", ");
                System.out.print((i + min) + ":" + count[i]);
                first = false;
            }
        }
        System.out.println("}");
    }

    /**
     * Mendapatkan hasil sorting
     *
     * @return Array yang sudah terurut
     */
    public int[] getSortedData() {
        return data;
    }

    /**
     * Mendapatkan jumlah perbandingan yang dilakukan
     *
     * @return Jumlah perbandingan
     */
    public int getComparisons() {
        return comparisons;
    }

    /**
     * Mendapatkan jumlah operasi yang dilakukan
     * (untuk Counting Sort lebih tepat menghitung operasi daripada swap)
     *
     * @return Jumlah operasi
     */
    public int getOperations() {
        return operations;
    }

    /**
     * Mendapatkan waktu eksekusi dalam nanoseconds
     *
     * @return Waktu eksekusi
     */
    public long getExecutionTime() {
        return endTime - startTime;
    }

    /**
     * Mendapatkan waktu eksekusi dalam milliseconds
     *
     * @return Waktu eksekusi dalam ms
     */
    public double getExecutionTimeMs() {
        return (endTime - startTime) / 1_000_000.0;
    }
}
