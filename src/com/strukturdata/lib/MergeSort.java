package com.strukturdata.lib;

/**
 * Implementasi algoritma Merge Sort untuk mengurutkan data dari terbesar ke terkecil
 * (Descending Order)
 *
 * Merge Sort adalah algoritma sorting yang menggunakan pendekatan Divide and Conquer
 * dengan cara membagi array menjadi sub-array yang lebih kecil, mengurutkannya,
 * kemudian menggabungkannya kembali.
 *
 * @author Hanivan Rizky S
 */
public class MergeSort {

    private int[] data;
    private int comparisons;
    private int swaps;
    private long startTime;
    private long endTime;
    private boolean enableLogging;
    private int step;

    /**
     * Constructor untuk inisialisasi data yang akan diurutkan
     *
     * @param data Array integer yang akan diurutkan
     */
    public MergeSort(int[] data) {
        this.data = data.clone(); // Clone untuk mempertahankan data original
        this.comparisons = 0;
        this.swaps = 0;
        this.enableLogging = false;
        this.step = 0;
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
     * Method utama untuk melakukan sorting
     * Menggunakan recursive approach untuk membagi dan menggabungkan array
     */
    public void sort() {
        startTime = System.nanoTime();
        if (enableLogging) {
            System.out.println("\n   PROSES MERGE SORT:");
            System.out.println("   " + "-".repeat(66));
            printArray("   Data Awal", data);
        }
        mergeSort(data, 0, data.length - 1);
        endTime = System.nanoTime();
        if (enableLogging) {
            printArray("   Data Akhir (Terurut)", data);
        }
    }

    /**
     * Recursive method untuk membagi array menjadi sub-array
     *
     * @param arr Array yang akan diurutkan
     * @param left Index kiri (awal)
     * @param right Index kanan (akhir)
     */
    private void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            // Temukan titik tengah
            int mid = left + (right - left) / 2;

            // Sort bagian kiri dan kanan secara rekursif
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);

            // Gabungkan kedua bagian yang sudah terurut
            merge(arr, left, mid, right);
        }
    }

    /**
     * Method untuk menggabungkan dua sub-array yang sudah terurut
     * menjadi satu array terurut (descending)
     *
     * @param arr Array yang akan digabungkan
     * @param left Index awal
     * @param mid Index tengah
     * @param right Index akhir
     */
    private void merge(int[] arr, int left, int mid, int right) {
        // Hitung ukuran dua sub-array
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // Buat array temporary
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];

        // Copy data ke array temporary
        for (int i = 0; i < n1; i++) {
            leftArray[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = arr[mid + 1 + j];
        }

        if (enableLogging) {
            step++;
            System.out.println("\n   Step " + step + " - Merge:");
            printSubArray("     Left ", leftArray);
            printSubArray("     Right", rightArray);
        }

        // Gabungkan array temporary kembali ke arr[]
        int i = 0, j = 0;
        int k = left;

        // Merge dengan urutan descending (terbesar ke terkecil)
        while (i < n1 && j < n2) {
            comparisons++;
            if (enableLogging) {
                System.out.println("     Comparing: " + leftArray[i] + " vs " + rightArray[j]);
            }
            if (leftArray[i] >= rightArray[j]) {
                arr[k] = leftArray[i];
                if (enableLogging) {
                    System.out.println("     → Taking " + leftArray[i] + " from left");
                }
                i++;
            } else {
                arr[k] = rightArray[j];
                if (enableLogging) {
                    System.out.println("     → Taking " + rightArray[j] + " from right");
                }
                j++;
            }
            swaps++;
            k++;
        }

        // Copy elemen yang tersisa dari leftArray jika ada
        while (i < n1) {
            arr[k] = leftArray[i];
            i++;
            k++;
            swaps++;
        }

        // Copy elemen yang tersisa dari rightArray jika ada
        while (j < n2) {
            arr[k] = rightArray[j];
            j++;
            k++;
            swaps++;
        }

        if (enableLogging) {
            printArray("     Result", arr);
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
     * Helper method untuk mencetak sub-array
     */
    private void printSubArray(String label, int[] arr) {
        System.out.print(label + ": [");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("]");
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
     * Mendapatkan jumlah swap/pemindahan yang dilakukan
     *
     * @return Jumlah swap
     */
    public int getSwaps() {
        return swaps;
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
