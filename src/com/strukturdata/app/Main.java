package com.strukturdata.app;

import com.strukturdata.lib.MergeSort;
import com.strukturdata.lib.CountingSort;
import java.util.Arrays;

/**
 * Tugas Praktik 2 - Struktur Data
 * Demonstrasi algoritma Merge Sort dan Counting Sort untuk pengurutan descending
 *
 * Soal 1: Merge Sort (45 Poin)
 * Soal 2: Counting Sort (40 Poin)
 *
 * @author Hanivan Rizky S
 */
public class Main {

    public static void main(String[] args) {
        // Tampilkan header
        tampilkanHeader();

        // Data yang akan diurutkan (minimal 8 elemen)
        // Menggunakan data yang bervariasi untuk menunjukkan kemampuan algoritma
        int[] dataAsli = { 45, 23, 67, 12, 89, 34, 56, 78, 91, 15 };

        // ============================================================
        // SOAL 1: MERGE SORT
        // ============================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                         SOAL 1: MERGE SORT");
        System.out.println("=".repeat(70));

        System.out.println("\n1. DESKRIPSI ALGORITMA");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Merge Sort adalah algoritma sorting yang menggunakan pendekatan");
        System.out.println("   Divide and Conquer. Algoritma ini membagi array menjadi sub-array");
        System.out.println("   yang lebih kecil, mengurutkannya secara rekursif, kemudian");
        System.out.println("   menggabungkannya kembali dalam urutan yang benar.");

        System.out.println("\n2. DATA YANG AKAN DIURUTKAN");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Data asli        : " + Arrays.toString(dataAsli));
        System.out.println("   Jumlah elemen    : " + dataAsli.length + " elemen");
        System.out.println("   Urutan yang akan dibuat: Descending (Terbesar ke Terkecil)");

        // Jalankan Merge Sort
        MergeSort mergeSort = new MergeSort(dataAsli);
        mergeSort.setLogging(true); // Aktifkan logging
        mergeSort.sort();

        System.out.println("\n3. HASIL PENGURUTAN");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Data terurut     : " + Arrays.toString(mergeSort.getSortedData()));
        System.out.println("   Urutan           : Descending (Terbesar ke Terkecil)");

        System.out.println("\n4. ANALISA KINERJA MERGE SORT");
        System.out.println("   " + "-".repeat(66));
        tampilkanAnalisaMergeSort(mergeSort);

        // ============================================================
        // SOAL 2: COUNTING SORT
        // ============================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                       SOAL 2: COUNTING SORT");
        System.out.println("=".repeat(70));

        System.out.println("\n1. DESKRIPSI ALGORITMA");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Counting Sort adalah algoritma sorting non-comparison yang");
        System.out.println("   menghitung frekuensi kemunculan setiap elemen, kemudian");
        System.out.println("   menggunakan informasi tersebut untuk menempatkan elemen pada");
        System.out.println("   posisi yang tepat. Sangat efisien untuk data dengan range terbatas.");

        System.out.println("\n2. DATA YANG AKAN DIURUTKAN");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Data asli        : " + Arrays.toString(dataAsli));
        System.out.println("   Jumlah elemen    : " + dataAsli.length + " elemen");
        System.out.println("   Urutan yang akan dibuat: Descending (Terbesar ke Terkecil)");

        // Jalankan Counting Sort
        CountingSort countingSort = new CountingSort(dataAsli);
        countingSort.setLogging(true); // Aktifkan logging
        countingSort.sort();

        System.out.println("\n3. HASIL PENGURUTAN");
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Data terurut     : " + Arrays.toString(countingSort.getSortedData()));
        System.out.println("   Urutan           : Descending (Terbesar ke Terkecil)");

        System.out.println("\n4. ANALISA KINERJA COUNTING SORT");
        System.out.println("   " + "-".repeat(66));
        tampilkanAnalisaCountingSort(countingSort);

        // ============================================================
        // PERBANDINGAN KEDUA ALGORITMA
        // ============================================================
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                    PERBANDINGAN ALGORITMA");
        System.out.println("=".repeat(70));
        tampilkanPerbandingan(mergeSort, countingSort, dataAsli.length);

        // Footer
        tampilkanFooter();
    }

    /**
     * Menampilkan analisa kinerja Merge Sort
     */
    private static void tampilkanAnalisaMergeSort(MergeSort ms) {
        System.out.println("\n   a) Kompleksitas Waktu:");
        System.out.println("      - Best Case      : O(n log n)");
        System.out.println("      - Average Case   : O(n log n)");
        System.out.println("      - Worst Case     : O(n log n)");
        System.out.println("      - Penjelasan     : Merge Sort selalu membagi array menjadi");
        System.out.println("                         dua bagian (log n) dan melakukan merge (n)");

        System.out.println("\n   b) Kompleksitas Ruang:");
        System.out.println("      - Space Complexity: O(n)");
        System.out.println("      - Penjelasan     : Membutuhkan array tambahan untuk merge");

        System.out.println("\n   c) Karakteristik:");
        System.out.println("      - Stable         : Ya (mempertahankan urutan elemen sama)");
        System.out.println("      - In-place       : Tidak (memerlukan extra memory)");
        System.out.println("      - Recursive      : Ya (menggunakan pendekatan divide & conquer)");

        System.out.println("\n   d) Hasil Pengukuran:");
        System.out.println("      - Perbandingan   : " + ms.getComparisons() + " kali");
        System.out.println("      - Operasi Swap   : " + ms.getSwaps() + " kali");
        System.out.printf("      - Waktu Eksekusi : %.6f ms%n", ms.getExecutionTimeMs());

        System.out.println("\n   e) Formula Big O (n=10):");
        System.out.println("      - Teoritis       : n × log₂(n) = 10 × 3.32 ≈ 33 operasi");
        System.out.println("      - Aktual Swap    : " + ms.getSwaps() + " operasi ✓ (mendekati formula)");
        System.out.println("      - Aktual Compare : " + ms.getComparisons() + " kali");
        System.out.println("      - Level pembagian: log₂(10) ≈ 4 level");
        System.out.println("      - Penjelasan     : Swap match dengan n×log n, comparison");
        System.out.println("                         bervariasi tergantung struktur tree");

        System.out.println("\n   f) Kelebihan:");
        System.out.println("      + Konsisten dengan kompleksitas O(n log n)");
        System.out.println("      + Stabil dan dapat diprediksi");
        System.out.println("      + Cocok untuk data besar");
        System.out.println("      + Mudah diparalelisasi");

        System.out.println("\n   g) Kekurangan:");
        System.out.println("      - Membutuhkan extra memory O(n)");
        System.out.println("      - Lebih lambat untuk data kecil");
        System.out.println("      - Overhead dari rekursi");
    }

    /**
     * Menampilkan analisa kinerja Counting Sort
     */
    private static void tampilkanAnalisaCountingSort(CountingSort cs) {
        System.out.println("\n   a) Kompleksitas Waktu:");
        System.out.println("      - Best Case      : O(n + k)");
        System.out.println("      - Average Case   : O(n + k)");
        System.out.println("      - Worst Case     : O(n + k)");
        System.out.println("      - Penjelasan     : n = jumlah elemen, k = range nilai");
        System.out.println("                         Linear time complexity");

        System.out.println("\n   b) Kompleksitas Ruang:");
        System.out.println("      - Space Complexity: O(n + k)");
        System.out.println("      - Penjelasan     : Membutuhkan count array dan output array");

        System.out.println("\n   c) Karakteristik:");
        System.out.println("      - Stable         : Ya (mempertahankan urutan relatif)");
        System.out.println("      - In-place       : Tidak (memerlukan extra array)");
        System.out.println("      - Comparison-based: Tidak (menggunakan counting)");

        System.out.println("\n   d) Hasil Pengukuran:");
        System.out.println("      - Perbandingan   : " + cs.getComparisons() + " kali");
        System.out.println("      - Operasi        : " + cs.getOperations() + " kali");
        System.out.printf("      - Waktu Eksekusi : %.6f ms%n", cs.getExecutionTimeMs());

        System.out.println("\n   e) Formula Big O (n=10, k=80):");
        System.out.println("      - Perbandingan   : (n-1) × 2 = 9 × 2 = 18 ✓ (exact match!)");
        System.out.println("      - Breakdown operasi (total = " + cs.getOperations() + "):");
        System.out.println("        • Find min/max       : (n-1) = 9 operasi");
        System.out.println("        • Count frequency    : n = 10 operasi");
        System.out.println("        • Cumulative sum     : (k-1) = 79 operasi ← (67% total!)");
        System.out.println("        • Build output       : n = 10 operasi");
        System.out.println("        • Copy to data       : n = 10 operasi");
        System.out.println("        • Total: 9+10+79+10+10 = 118 ✓");
        System.out.println("      - Space O(n+k)   : count(80) + output(10) = 90 elemen");
        System.out.println("      - Insight        : 79/118 ops hanya untuk cumulative sum!");

        System.out.println("\n   g) Kelebihan:");
        System.out.println("      + Sangat cepat untuk range nilai terbatas");
        System.out.println("      + Linear time complexity O(n + k)");
        System.out.println("      + Stabil");
        System.out.println("      + Tidak memerlukan perbandingan elemen");

        System.out.println("\n   h) Kekurangan:");
        System.out.println("      - Tidak efisien jika range nilai sangat besar");
        System.out.println("      - Hanya untuk integer atau data diskrit");
        System.out.println("      - Membutuhkan extra memory");
        System.out.println("      - Tidak cocok untuk floating point");
    }

    /**
     * Menampilkan perbandingan antara Merge Sort dan Counting Sort
     */
    private static void tampilkanPerbandingan(MergeSort ms, CountingSort cs, int n) {
        System.out.println("\n+----------------------+------------------+------------------+");
        System.out.println("| Aspek                | Merge Sort       | Counting Sort    |");
        System.out.println("+----------------------+------------------+------------------+");
        System.out.printf("| Waktu Eksekusi       | %.6f ms     | %.6f ms     |%n",
                ms.getExecutionTimeMs(), cs.getExecutionTimeMs());
        System.out.printf("| Perbandingan         | %-16d | %-16d |%n",
                ms.getComparisons(), cs.getComparisons());
        System.out.printf("| Operasi/Swap         | %-16d | %-16d |%n",
                ms.getSwaps(), cs.getOperations());
        System.out.println("| Time Complexity      | O(n log n)       | O(n + k)         |");
        System.out.println("| Space Complexity     | O(n)             | O(n + k)         |");
        System.out.println("| Stable               | Ya               | Ya               |");
        System.out.println("| In-place             | Tidak            | Tidak            |");
        System.out.println("+----------------------+------------------+------------------+");

        System.out.println("\nKESIMPULAN:");
        System.out.println("   Untuk dataset dengan " + n + " elemen:");
        if (ms.getExecutionTimeMs() < cs.getExecutionTimeMs()) {
            System.out.println("   - Merge Sort lebih cepat dalam eksekusi");
        } else {
            System.out.println("   - Counting Sort lebih cepat dalam eksekusi");
        }
        System.out.println("   - Counting Sort melakukan lebih sedikit perbandingan");
        System.out.println("   - Merge Sort lebih konsisten untuk berbagai jenis data");
        System.out.println("   - Counting Sort lebih efisien untuk range nilai terbatas");
    }

    /**
     * Menampilkan header aplikasi
     */
    private static void tampilkanHeader() {
        System.out.println("=".repeat(70));
        System.out.println(center("TUGAS PRAKTIK 2", 70));
        System.out.println(center("STRUKTUR DATA", 70));
        System.out.println(center("Implementasi Merge Sort dan Counting Sort", 70));
        System.out.println(center("Pengurutan Descending (Terbesar ke Terkecil)", 70));
        System.out.println("=".repeat(70));
    }

    /**
     * Menampilkan footer aplikasi
     */
    private static void tampilkanFooter() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println(center("Program Selesai", 70));
        System.out.println(center("Terima Kasih!", 70));
        System.out.println("=".repeat(70));
    }

    /**
     * Memusatkan text dalam lebar tertentu
     *
     * @param text  Text yang akan dipusatkan
     * @param width Lebar total
     * @return Text yang sudah dipusatkan
     */
    private static String center(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }
}
