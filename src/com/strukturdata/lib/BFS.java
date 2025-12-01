package com.strukturdata.lib;

import java.util.*;

/**
 * Implementasi algoritma Breadth-First Search (BFS) untuk pencarian dalam graf
 *
 * BFS adalah algoritma traversal graf yang menggunakan pendekatan melebar
 * dengan menjelajahi semua tetangga pada level yang sama sebelum ke level berikutnya
 *
 * @author Hanivan Rizky S
 */
public class BFS {

    private Map<String, List<String>> graph;
    private Set<String> visited;
    private List<String> searchPath;
    private Queue<String> queue;
    private int comparisons;
    private boolean enableLogging;
    private String target;
    private boolean found;
    private List<String> allNodes; // For metrics table

    /**
     * Constructor untuk inisialisasi graf kosong
     */
    public BFS() {
        this.graph = new HashMap<>();
        this.visited = new HashSet<>();
        this.searchPath = new ArrayList<>();
        this.queue = new LinkedList<>();
        this.comparisons = 0;
        this.enableLogging = false;
        this.found = false;
        this.allNodes = Arrays.asList("a1", "a2", "a3", "a4", "a5", "a6", "a7", "a8");
    }

    /**
     * Mengaktifkan logging untuk melihat proses pencarian
     *
     * @param enable true untuk mengaktifkan logging
     */
    public void setLogging(boolean enable) {
        this.enableLogging = enable;
    }

    /**
     * Menambahkan edge ke graf (undirected)
     *
     * @param from Node asal
     * @param to Node tujuan
     */
    public void addEdge(String from, String to) {
        graph.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
        graph.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
    }

    /**
     * Membangun graf dengan 8 node (a1-a8) sesuai soal
     */
    public void buildGraph() {
        if (enableLogging) {
            System.out.println("\n   MEMBANGUN GRAF:");
            System.out.println("   " + "-".repeat(66));
            System.out.println("   Membuat graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8");
        }

        // Definisikan hubungan antar node
        // Graf yang terhubung dengan berbagai jalur
        addEdge("a1", "a2");
        addEdge("a1", "a3");
        addEdge("a2", "a4");
        addEdge("a2", "a5");
        addEdge("a3", "a6");
        addEdge("a4", "a7");
        addEdge("a5", "a8");
        addEdge("a6", "a7");
        addEdge("a7", "a8");

        if (enableLogging) {
            System.out.println("\n   Struktur Graf:");
            System.out.println("   a1 terhubung ke: a2, a3");
            System.out.println("   a2 terhubung ke: a1, a4, a5");
            System.out.println("   a3 terhubung ke: a1, a6");
            System.out.println("   a4 terhubung ke: a2, a7");
            System.out.println("   a5 terhubung ke: a2, a8");
            System.out.println("   a6 terhubung ke: a3, a7");
            System.out.println("   a7 terhubung ke: a4, a6, a8");
            System.out.println("   a8 terhubung ke: a5, a7");
        }
    }

    /**
     * Method utama untuk melakukan pencarian dengan BFS
     *
     * @param startNode Node awal pencarian
     * @param targetNode Node yang dicari
     * @return true jika node ditemukan, false jika tidak
     */
    public boolean search(String startNode, String targetNode) {
        this.target = targetNode;
        this.found = false;
        visited.clear();
        searchPath.clear();
        queue.clear();

        if (enableLogging) {
            System.out.println("\n   PROSES PENCARIAN BFS:");
            System.out.println("   " + "-".repeat(66));
            System.out.println("   Node awal: " + startNode);
            System.out.println("   Node target: " + targetNode);
            System.out.println("\n   Memulai pencarian dari node: " + startNode);
        }

        boolean result = bfsIterative(startNode);

        if (enableLogging) {
            System.out.println("\n   HASIL PENCARIAN:");
            System.out.println("   " + "-".repeat(66));
            System.out.println("   Target '" + targetNode + "' " + (result ? "DITEMUKAN" : "TIDAK DITEMUKAN"));
            System.out.println("   Path yang ditempuh: " + String.join(" -> ", searchPath));
            System.out.println("   Jumlah node dikunjungi: " + visited.size());
            System.out.println("   Jumlah perbandingan: " + comparisons);
            displayFinalMetricsTable();
        }

        return result;
    }

    /**
     * Method iteratif untuk implementasi BFS
     *
     * @param startNode Node awal pencarian
     * @return true jika target ditemukan
     */
    private boolean bfsIterative(String startNode) {
        // Tambahkan node awal ke queue
        queue.add(startNode);

        while (!queue.isEmpty() && !found) {
            // Ambil node dari depan queue
            String current = queue.poll();

            logNodeVisit(current);

            // Cek apakah node sudah dikunjungi
            comparisons++;
            if (visited.contains(current)) {
                logAlreadyVisited(current);
                continue;
            }

            // Tandai node sebagai visited
            visited.add(current);
            searchPath.add(current);

            if (enableLogging) {
                displayMetricsTable(current);
            }

            // Cek apakah node ini adalah target
            comparisons++;
            if (current.equals(target)) {
                logTargetFound(current);
                found = true;
                return true;
            }

            logNotTarget(current);

            // Dapatkan semua tetangga dan urutkan untuk konsistensi
            List<String> neighbors = graph.getOrDefault(current, new ArrayList<>());
            Collections.sort(neighbors);

            logAvailableNeighbors(neighbors);

            // Tambahkan semua tetangga yang belum dikunjungi ke queue
            for (int i = 0; i < neighbors.size(); i++) {
                String neighbor = neighbors.get(i);
                String position = getNeighborPosition(i, neighbors.size());

                comparisons++;

                if (!visited.contains(neighbor) && !queue.contains(neighbor)) {
                    queue.add(neighbor);
                    logAddingToQueue(neighbor, position);
                } else {
                    logSkippingNeighbor(neighbor, position, "sudah di-queue atau dikunjungi");
                }
            }
        }

        return false;
    }

    /**
     * Mendapatkan path pencarian
     *
     * @return List node yang dikunjungi secara berurutan
     */
    public List<String> getSearchPath() {
        return new ArrayList<>(searchPath);
    }

    /**
     * Mendapatkan semua node yang telah dikunjungi
     *
     * @return Set node yang telah dikunjungi
     */
    public Set<String> getVisitedNodes() {
        return new HashSet<>(visited);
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
     * Menampilkan visualisasi graf sederhana
     */
    public void visualizeGraph() {
        System.out.println("\n   VISUALISASI GRAF:");
        System.out.println("   " + "-".repeat(66));
        
        System.out.println("\n       a1");
        System.out.println("      /  \\");
        System.out.println("    a2    a3");
        System.out.println("   / \\    |");
        System.out.println(" a4  a5  a6");
        System.out.println("  \\   \\   |");
        System.out.println("   a7---a8");
        System.out.println("\n   Keterangan:");
        System.out.println("   - Garis menunjukkan hubungan antar node");
        System.out.println("   - BFS akan menjelajahi level per level (melebar)");
    }

    /**
     * Menampilkan tabel metrik visited nodes (runtime)
     *
     * @param currentNode Node yang sedang diproses saat ini
     */
    private void displayMetricsTable(String currentNode) {
        System.out.println("\n   METRICS TABLE (Runtime):");
        System.out.println("   " + "-".repeat(66));

        // Header
        System.out.print("   Node  | ");
        for (String node : allNodes) {
            System.out.print(String.format("%-4s ", node));
        }
        System.out.println();
        System.out.println("   " + "-".repeat(66));

        // Status row
        System.out.print("   Status| ");
        for (String node : allNodes) {
            if (visited.contains(node)) {
                if (node.equals(currentNode)) {
                    System.out.print("(1)  "); // Current node being visited
                } else {
                    System.out.print("1    ");
                }
            } else {
                System.out.print("0    ");
            }
        }
        System.out.println();
        System.out.println("   " + "-".repeat(66));
        System.out.println("   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node");
    }

    /**
     * Menampilkan tabel metrik final setelah pencarian selesai
     */
    private void displayFinalMetricsTable() {
        System.out.println("\n   FINAL METRICS TABLE:");
        System.out.println("   " + "-".repeat(66));

        // Header baris
        System.out.print("        | ");
        for (int i = 0; i < allNodes.size(); i++) {
            System.out.print(String.format("%-4d ", i));
        }
        System.out.println();
        System.out.println("   " + "-".repeat(66));

        // Buat matriks untuk setiap node
        for (int row = 0; row < allNodes.size(); row++) {
            String rowNode = allNodes.get(row);
            System.out.print(String.format("   %-5s| ", rowNode));

            for (int col = 0; col < allNodes.size(); col++) {
                String colNode = allNodes.get(col);

                // Cek apakah ada edge antara rowNode dan colNode
                boolean hasEdge = graph.getOrDefault(rowNode, new ArrayList<>()).contains(colNode);

                // Tampilkan status
                if (row == col) {
                    System.out.print("0    "); // Diagonal
                } else if (hasEdge) {
                    if (visited.contains(rowNode) && visited.contains(colNode)) {
                        System.out.print("1    "); // Both visited and connected
                    } else {
                        System.out.print("1    "); // Connected but not both visited
                    }
                } else {
                    System.out.print("0    "); // Not connected
                }
            }

            // Tambahkan marker untuk node yang dikunjungi
            if (visited.contains(rowNode)) {
                System.out.print("  <- Visited");
            }
            System.out.println();
        }

        System.out.println("   " + "-".repeat(66));
        System.out.println("   Adjacency Matrix with Visited Markers");
        System.out.println("   Total nodes visited: " + visited.size() + "/" + allNodes.size());
        System.out.println("   Search path: " + String.join(" -> ", searchPath));
    }

    /**
     * Reset state untuk pencarian baru
     */
    public void reset() {
        visited.clear();
        searchPath.clear();
        queue.clear();
        comparisons = 0;
        found = false;
    }

    // ==================== LOGGING METHODS ====================

    /**
     * Log ketika mengunjungi node baru
     *
     * @param node Node yang dikunjungi
     */
    private void logNodeVisit(String node) {
        if (!enableLogging) return;

        System.out.println("\n   Mengunjungi node: " + node);
        System.out.println("   Queue saat ini: " + queue);
        System.out.println("   Path saat ini: " + String.join(" -> ", searchPath));
    }

    /**
     * Log ketika node sudah pernah dikunjungi
     *
     * @param node Node yang sudah dikunjungi
     */
    private void logAlreadyVisited(String node) {
        if (!enableLogging) return;
        System.out.println("   Node " + node + " sudah dikunjungi, skip");
    }

    /**
     * Log ketika target ditemukan
     *
     * @param node Node target yang ditemukan
     */
    private void logTargetFound(String node) {
        if (!enableLogging) return;
        System.out.println("   ✓ TARGET DITEMUKAN: " + node);
    }

    /**
     * Log ketika node bukan target
     *
     * @param node Node yang sedang diperiksa
     */
    private void logNotTarget(String node) {
        if (!enableLogging) return;
        System.out.println("   " + node + " bukan target, menambahkan tetangga ke queue...");
    }

    /**
     * Log daftar tetangga yang tersedia
     *
     * @param neighbors List tetangga
     */
    private void logAvailableNeighbors(List<String> neighbors) {
        if (!enableLogging || neighbors.isEmpty()) return;

        System.out.print("   Tetangga yang tersedia: ");
        for (int i = 0; i < neighbors.size(); i++) {
            System.out.print(neighbors.get(i));
            if (i < neighbors.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    /**
     * Log ketika menambahkan tetangga ke queue
     *
     * @param neighbor Node tetangga
     * @param position Posisi tetangga (kiri/tengah/kanan)
     */
    private void logAddingToQueue(String neighbor, String position) {
        if (!enableLogging) return;
        System.out.println("   → Menambahkan tetangga" + position + " ke queue: " + neighbor);
    }

    /**
     * Log ketika melewati tetangga
     *
     * @param neighbor Node tetangga
     * @param position Posisi tetangga (kiri/tengah/kanan)
     * @param reason Alasan melewati
     */
    private void logSkippingNeighbor(String neighbor, String position, String reason) {
        if (!enableLogging) return;
        System.out.println("   ✗ Tetangga" + position + " " + neighbor + " " + reason + ", skip");
    }

    /**
     * Mendapatkan posisi tetangga dalam format string
     *
     * @param index Index tetangga dalam list
     * @param totalNeighbors Total jumlah tetangga
     * @return String posisi (kiri/tengah/kanan) atau kosong
     */
    private String getNeighborPosition(int index, int totalNeighbors) {
        if (totalNeighbors <= 1) {
            return "";
        }

        if (index == 0) {
            return " (kiri)";
        } else if (index == totalNeighbors - 1) {
            return " (kanan)";
        } else {
            return " (tengah)";
        }
    }
}