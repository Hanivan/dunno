package com.strukturdata.app;

import com.strukturdata.lib.DFS;
import com.strukturdata.lib.BFS;
import com.strukturdata.util.UIUtil;
import java.util.Scanner;

/**
 * Tugas Praktik 3 - Struktur Data
 * Demonstrasi algoritma DFS dan BFS untuk pencarian dalam graf
 *
 * Soal 1: Depth-First Search (DFS) (45 Poin)
 * Soal 2: Breadth-First Search (BFS) (40 Poin)
 *
 * @author Hanivan Rizky S
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Tampilkan header
        tampilkanHeader();

        // ============================================================
        // SOAL 1: DEPTH-FIRST SEARCH (DFS)
        // ============================================================
        System.out.println();
        UIUtil.tampilkanHeader("SOAL 1: DEPTH-FIRST SEARCH");

        UIUtil.tampilkanSectionHeader(1, "DESKRIPSI ALGORITMA");
        UIUtil.tampilkanDenganIndent("Depth-First Search (DFS) adalah algoritma traversal graf yang");
        UIUtil.tampilkanDenganIndent("menggunakan pendekatan mendalam. Algoritma ini menjelajahi");
        UIUtil.tampilkanDenganIndent("sebanyak mungkin cabang sebelum kembali (backtrack) ke node");
        UIUtil.tampilkanDenganIndent("sebelumnya. DFS menggunakan struktur data stack (rekursif).");

        UIUtil.tampilkanSectionHeader(2, "GRAF YANG DIGUNAKAN");
        UIUtil.tampilkanDenganIndent("Graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8");
        UIUtil.tampilkanDenganIndent("Hubungan antar node telah ditentukan secara khusus");

        // Jalankan DFS
        DFS dfs = new DFS();
        dfs.setLogging(true);
        dfs.buildGraph();
        dfs.visualizeGraph();

        UIUtil.tampilkanSectionHeader(3, "INPUT PENCARIAN");
        System.out.print("   Masukkan node awal (a1-a8): ");
        String startNodeDFS = "a1"; // Default untuk demo
        System.out.println(startNodeDFS);
        System.out.print("   Masukkan node target (a1-a8): ");
        String targetNodeDFS = "a8"; // Default untuk demo
        System.out.println(targetNodeDFS);

        // Validasi input
        if (!isValidNode(startNodeDFS) || !isValidNode(targetNodeDFS)) {
            System.out.println("   ❌ Input tidak valid! Gunakan format a1, a2, ..., a8");
        } else {
            UIUtil.tampilkanSectionHeader(4, "PROSES PENCARIAN DFS");
            boolean dfsResult = dfs.search(startNodeDFS, targetNodeDFS);

            UIUtil.tampilkanSectionHeader(5, "HASIL PENCARIAN DFS");
            tampilkanAnalisaDFS(dfs, dfsResult);
        }

        // ============================================================
        // SOAL 2: BREADTH-FIRST SEARCH (BFS)
        // ============================================================
        System.out.println();
        UIUtil.tampilkanHeader("SOAL 2: BREADTH-FIRST SEARCH");

        UIUtil.tampilkanSectionHeader(1, "DESKRIPSI ALGORITMA");
        UIUtil.tampilkanDenganIndent("Breadth-First Search (BFS) adalah algoritma traversal graf yang");
        UIUtil.tampilkanDenganIndent("menggunakan pendekatan melebar. Algoritma ini menjelajahi semua");
        UIUtil.tampilkanDenganIndent("tetangga pada level yang sama sebelum ke level berikutnya.");
        UIUtil.tampilkanDenganIndent("BFS menggunakan struktur data queue.");

        UIUtil.tampilkanSectionHeader(2, "GRAF YANG DIGUNAKAN");
        UIUtil.tampilkanDenganIndent("Graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8");
        UIUtil.tampilkanDenganIndent("Hubungan antar node sama seperti DFS");

        // Jalankan BFS
        BFS bfs = new BFS();
        bfs.setLogging(true);
        bfs.buildGraph();
        bfs.visualizeGraph();

        UIUtil.tampilkanSectionHeader(3, "INPUT PENCARIAN");
        System.out.print("   Masukkan node awal (a1-a8): ");
        String startNodeBFS = "a1"; // Default untuk demo
        System.out.println(startNodeBFS);
        System.out.print("   Masukkan node target (a1-a8): ");
        String targetNodeBFS = "a8"; // Default untuk demo
        System.out.println(targetNodeBFS);

        // Validasi input
        if (!isValidNode(startNodeBFS) || !isValidNode(targetNodeBFS)) {
            UIUtil.tampilkanPesanError("Input tidak valid! Gunakan format a1, a2, ..., a8");
        } else {
            UIUtil.tampilkanSectionHeader(4, "PROSES PENCARIAN BFS");
            boolean bfsResult = bfs.search(startNodeBFS, targetNodeBFS);

            UIUtil.tampilkanSectionHeader(5, "HASIL PENCARIAN BFS");
            tampilkanAnalisaBFS(bfs, bfsResult);
        }

        scanner.close();
        // Footer
        tampilkanFooter();
    }

    /**
     * Validasi input node
     */
    private static boolean isValidNode(String node) {
        return node != null && node.matches("a[1-8]");
    }

    /**
     * Menampilkan analisa kinerja DFS
     */
    private static void tampilkanAnalisaDFS(DFS dfs, boolean result) {
        System.out.println("\n   a) Kompleksitas Waktu:");
        System.out.println("      - Best Case      : O(V + E)");
        System.out.println("      - Average Case   : O(V + E)");
        System.out.println("      - Worst Case     : O(V + E)");
        System.out.println("      - Penjelasan     : V = jumlah vertex, E = jumlah edge");
        System.out.println("                         DFS mengunjungi setiap vertex dan edge sekali");

        System.out.println("\n   b) Kompleksitas Ruang:");
        System.out.println("      - Space Complexity: O(V)");
        System.out.println("      - Penjelasan     : Membutuhkan stack untuk rekursif dan visited set");

        System.out.println("\n   c) Karakteristik:");
        System.out.println("      - Complete       : Ya (menemukan semua reachable nodes)");
        System.out.println("      - Optimal        : Tidak (tidak selalu menemukan path terpendek)");
        System.out.println("      - Strategy       : Depth-first (mendalam)");

        System.out.println("\n   d) Hasil Pengukuran:");
        System.out.println("      - Perbandingan   : " + dfs.getComparisons() + " kali");
        System.out.println("      - Node dikunjungi: " + dfs.getVisitedNodes().size() + " node");

        System.out.println("\n   e) Path Pencarian:");
        System.out.println("      - Path lengkap   : " + String.join(" -> ", dfs.getSearchPath()));
        System.out.println("      - Hasil          : " + (result ? "TARGET DITEMUKAN" : "TARGET TIDAK DITEMUKAN"));

        System.out.println("\n   f) Kelebihan:");
        System.out.println("      + Memori lebih rendah untuk graf sparse");
        System.out.println("      + Baik untuk mencari path tertentu");
        System.out.println("      + Implementasi sederhana dengan rekursi");
        System.out.println("      + Cocok untuk graf dalam");

        System.out.println("\n   g) Kekurangan:");
        System.out.println("      - Tidak menjamin path terpendek");
        System.out.println("      - Bisa terjebak dalam graf yang sangat dalam");
        System.out.println("      - Tidak optimal untuk graf sangat lebar");
    }

    /**
     * Menampilkan analisa kinerja BFS
     */
    private static void tampilkanAnalisaBFS(BFS bfs, boolean result) {
        System.out.println("\n   a) Kompleksitas Waktu:");
        System.out.println("      - Best Case      : O(V + E)");
        System.out.println("      - Average Case   : O(V + E)");
        System.out.println("      - Worst Case     : O(V + E)");
        System.out.println("      - Penjelasan     : V = jumlah vertex, E = jumlah edge");
        System.out.println("                         BFS mengunjungi setiap vertex dan edge sekali");

        System.out.println("\n   b) Kompleksitas Ruang:");
        System.out.println("      - Space Complexity: O(V)");
        System.out.println("      - Penjelasan     : Membutuhkan queue dan visited set");

        System.out.println("\n   c) Karakteristik:");
        System.out.println("      - Complete       : Ya (menemukan semua reachable nodes)");
        System.out.println("      - Optimal        : Ya (menemukan path terpendek untuk unweighted graf)");
        System.out.println("      - Strategy       : Breadth-first (melebar)");

        System.out.println("\n   d) Hasil Pengukuran:");
        System.out.println("      - Perbandingan   : " + bfs.getComparisons() + " kali");
        System.out.println("      - Node dikunjungi: " + bfs.getVisitedNodes().size() + " node");

        System.out.println("\n   e) Path Pencarian:");
        System.out.println("      - Path lengkap   : " + String.join(" -> ", bfs.getSearchPath()));
        System.out.println("      - Hasil          : " + (result ? "TARGET DITEMUKAN" : "TARGET TIDAK DITEMUKAN"));

        System.out.println("\n   f) Kelebihan:");
        System.out.println("      + Menjamin path terpendek (unweighted graf)");
        System.out.println("      + Baik untuk mencari node terdekat");
        System.out.println("      + Tidak terjebak dalam graf dalam");
        System.out.println("      + Cocok untuk graf lebar");

        System.out.println("\n   g) Kekurangan:");
        System.out.println("      - Memori lebih tinggi untuk graf lebar");
        System.out.println("      - Tidak efisien untuk graf sangat dalam");
        System.out.println("      - Memerlukan queue tambahan");
    }



    /**
     * Menampilkan header aplikasi
     */
    private static void tampilkanHeader() {
        UIUtil.tampilkanHeaderAplikasi(
            "TUGAS PRAKTIK 3",
            "STRUKTUR DATA",
            "Implementasi DFS dan BFS untuk Pencarian Graf"
        );
    }

    /**
     * Menampilkan footer aplikasi
     */
    private static void tampilkanFooter() {
        UIUtil.tampilkanFooter();
    }
}
