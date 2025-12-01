# Assignment 3 - Data Structures

Implementation of DFS and BFS Graph Search Algorithms

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)

---

## Description

This Java program was created to fulfill Assignment 3 for Data Structures course. This program demonstrates the implementation of two graph search algorithms: **Depth-First Search (DFS)** (45 points) and **Breadth-First Search (BFS)** (40 points) for searching nodes in a graph with 8 nodes (a1-a8).

---

## Questions and Implementation

### Question 1: Depth-First Search (DFS) (45 Points)
**Question:** Create a Java program that searches for a number n in a graph using Depth-First Search (DFS). Use a graph with 8 nodes representing a1, a2, a3, a4, a5, a6, a7, a8 (define the connections between nodes yourself). Explain the step-by-step search process and illustrate it in detail.

**Implementation:**
- **File:** `src/com/strukturdata/lib/DFS.java`
- **Algorithm:** Recursive depth-first traversal
- **Graph:** 8 nodes (a1-a8) with custom edge connections
- **Search:** From a1 to a8 (demonstrated in output)

**Key Features:**
```java
public class DFS {
    private Map<String, List<String>> graph;
    private Set<String> visited;
    private List<String> searchPath;
    private int comparisons;

    public boolean search(String startNode, String targetNode) {
        return dfsRecursive(startNode);
    }

    private boolean dfsRecursive(String node) {
        visited.add(node);
        searchPath.add(node);
        
        if (node.equals(target)) {
            return true; // Target found
        }
        
        // Explore neighbors recursively
        for (String neighbor : graph.getOrDefault(node, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                if (dfsRecursive(neighbor)) {
                    return true;
                }
            }
        }
        return false;
    }
}
```

**Location:** DFS.java:13-260

---

### Question 2: Breadth-First Search (BFS) (40 Points)
**Question:** Create a Java program that searches for a number n in a graph using Breadth-First Search (BFS). Use a graph with 8 nodes representing a1, a2, a3, a4, a5, a6, a7, a8 (define the connections between nodes yourself). Explain the step-by-step search process and illustrate it in detail.

**Implementation:**
- **File:** `src/com/strukturdata/lib/BFS.java`
- **Algorithm:** Iterative breadth-first traversal with queue
- **Graph:** Same 8 nodes (a1-a8) as DFS
- **Search:** From a1 to a8 (demonstrated in output)

**Key Features:**
```java
public class BFS {
    private Map<String, List<String>> graph;
    private Set<String> visited;
    private Queue<String> queue;
    private List<String> searchPath;
    private int comparisons;

    public boolean search(String startNode, String targetNode) {
        queue.add(startNode);
        
        while (!queue.isEmpty()) {
            String current = queue.poll();
            
            if (!visited.contains(current)) {
                visited.add(current);
                searchPath.add(current);
                
                if (current.equals(target)) {
                    return true; // Target found
                }
                
                // Add all unvisited neighbors to queue
                for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                    if (!visited.contains(neighbor) && !queue.contains(neighbor)) {
                        queue.add(neighbor);
                    }
                }
            }
        }
        return false;
    }
}
```

**Location:** BFS.java:13-260

---

## Project Structure

```
tugas-3/
│
├── src/
│   └── com/
│       └── strukturdata/
│           ├── app/
│           │   └── Main.java              # Main program demonstrating both algorithms
│           ├── lib/
│           │   ├── DFS.java               # Depth-First Search implementation
│           │   └── BFS.java               # Breadth-First Search implementation
│           └── util/
│               └── UIUtil.java            # UI/TUI utility for separators and formatting
│
├── bin/                                   # Compiled files
├── Makefile                               # Build & run automation
├── strukturdata                           # Executable file (after make exec)
├── .gitignore                             # Git ignore configuration
└── README.md                              # This documentation
```

---

## Technology

- **Language**: Java 11+ (Tested: Java 25.0.1)
- **Build Tool**: Make
- **Packages**:
  - `com.strukturdata.app` (Main application)
  - `com.strukturdata.lib` (Algorithm implementations)
  - `com.strukturdata.util` (Utility classes for UI/TUI)
- **IDE**: Any Java IDE (VS Code, IntelliJ IDEA, Eclipse)
- **Data Structures**: Graph, HashMap, ArrayList, Queue, Stack (via recursion)

---

## How to Run

### Prerequisites
- Java JDK 11 or higher
- Make (optional, for build automation)

### Quick Start

#### Using Makefile (Recommended)

```bash
# 1. Navigate to project directory
cd tugas-3

# 2. Build and create executable
make exec

# 3. Run the program
./strukturdata
```

#### Other Make Commands

```bash
make help      # Show help
make build     # Compile to bin/
make start     # Run (without recompiling)
make run       # Compile and run
make clean     # Clean build artifacts
```

### Manual Compilation

```bash
# Compile all source files
javac -d bin src/com/strukturdata/lib/*.java src/com/strukturdata/util/*.java src/com/strukturdata/app/*.java

# Run the program
java -cp bin com.strukturdata.app.Main

# Verify compilation
ls -la bin/com/strukturdata/lib/
ls -la bin/com/strukturdata/util/
ls -la bin/com/strukturdata/app/
```

---

## Sample Output

```
======================================================================
                           TUGAS PRAKTIK 3
                            STRUKTUR DATA
            Implementasi DFS dan BFS untuk Pencarian Graf
======================================================================

======================================================================
                      SOAL 1: DEPTH-FIRST SEARCH
======================================================================

1. DESKRIPSI ALGORITMA
   ------------------------------------------------------------------
   Depth-First Search (DFS) adalah algoritma traversal graf yang
   menggunakan pendekatan mendalam. Algoritma ini menjelajahi
   sebanyak mungkin cabang sebelum kembali (backtrack) ke node
   sebelumnya. DFS menggunakan struktur data stack (rekursif).

2. GRAF YANG DIGUNAKAN
   ------------------------------------------------------------------
   Graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8
   Hubungan antar node telah ditentukan secara khusus

   MEMBANGUN GRAF:
   ------------------------------------------------------------------
   Membuat graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8

   Struktur Graf:
   a1 terhubung ke: a2, a3
   a2 terhubung ke: a1, a4, a5
   a3 terhubung ke: a1, a6
   a4 terhubung ke: a2, a7
   a5 terhubung ke: a2, a8
   a6 terhubung ke: a3, a7
   a7 terhubung ke: a4, a6, a8
   a8 terhubung ke: a5, a7

   VISUALISASI GRAF:
   ------------------------------------------------------------------

       a1
      /  \
    a2    a3
   / \    |
 a4  a5  a6
  \   \   |
   a7---a8

   Keterangan:
   - Garis menunjukkan hubungan antar node
   - DFS akan menjelajahi mendalam sebelum backtrack

3. INPUT PENCARIAN
   ------------------------------------------------------------------
   Masukkan node awal (a1-a8): a1
   Masukkan node target (a1-a8): a8

4. PROSES PENCARIAN DFS
   ------------------------------------------------------------------

   PROSES PENCARIAN DFS:
   ------------------------------------------------------------------
   Node awal: a1
   Node target: a8

   Memulai pencarian dari node: a1

   Mengunjungi node: a1
   Stack saat ini: a1

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| (1)  0    0    0    0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a1 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a2, a3
   → Menjelajahi tetangga (kiri): a2

   Mengunjungi node: a2
   Stack saat ini: a1 -> a2

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    (1)  0    0    0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a2 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a1, a4, a5
   ✗ Tetangga (kiri) a1 sudah dikunjungi, skip
   → Menjelajahi tetangga (tengah): a4

   Mengunjungi node: a4
   Stack saat ini: a1 -> a2 -> a4

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    0    (1)  0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a4 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a2, a7
   ✗ Tetangga (kiri) a2 sudah dikunjungi, skip
   → Menjelajahi tetangga (kanan): a7

   Mengunjungi node: a7
   Stack saat ini: a1 -> a2 -> a4 -> a7

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    0    1    0    0    (1)  0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a7 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a4, a6, a8
   ✗ Tetangga (kiri) a4 sudah dikunjungi, skip
   → Menjelajahi tetangga (tengah): a6

   Mengunjungi node: a6
   Stack saat ini: a1 -> a2 -> a4 -> a7 -> a6

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    0    1    0    (1)  1    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a6 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a3, a7
   → Menjelajahi tetangga (kiri): a3

   Mengunjungi node: a3
   Stack saat ini: a1 -> a2 -> a4 -> a7 -> a6 -> a3

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    (1)  1    0    1    1    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a3 bukan target, melanjutkan ke tetangga...
   Tetangga yang tersedia: a1, a6
   ✗ Tetangga (kiri) a1 sudah dikunjungi, skip
   ✗ Tetangga (kanan) a6 sudah dikunjungi, skip
   Backtrack dari node: a3
   ✗ Tetangga (kanan) a7 sudah dikunjungi, skip
   Backtrack dari node: a6
   → Menjelajahi tetangga (kanan): a8

   Mengunjungi node: a8
   Stack saat ini: a1 -> a2 -> a4 -> a7 -> a8

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    1    0    1    1    (1)
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   ✓ TARGET DITEMUKAN: a8

   HASIL PENCARIAN:
   ------------------------------------------------------------------
   Target 'a8' DITEMUKAN
   Path yang ditempuh: a1 -> a2 -> a4 -> a7 -> a8
   Jumlah node dikunjungi: 7
   Jumlah perbandingan: 19

   FINAL METRICS TABLE:
   ------------------------------------------------------------------
        | 0    1    2    3    4    5    6    7
   ------------------------------------------------------------------
   a1   | 0    1    1    0    0    0    0    0      <- Visited
   a2   | 1    0    0    1    1    0    0    0      <- Visited
   a3   | 1    0    0    0    0    1    0    0      <- Visited
   a4   | 0    1    0    0    0    0    1    0      <- Visited
   a5   | 0    1    0    0    0    0    0    1
   a6   | 0    0    1    0    0    0    1    0      <- Visited
   a7   | 0    0    0    1    0    1    0    1      <- Visited
   a8   | 0    0    0    0    1    0    1    0      <- Visited
   ------------------------------------------------------------------
   Adjacency Matrix with Visited Markers
   Total nodes visited: 7/8
   Search path: a1 -> a2 -> a4 -> a7 -> a8

5. HASIL PENCARIAN DFS
   ------------------------------------------------------------------

   a) Kompleksitas Waktu:
      - Best Case      : O(V + E)
      - Average Case   : O(V + E)
      - Worst Case     : O(V + E)
      - Penjelasan     : V = jumlah vertex, E = jumlah edge
                         DFS mengunjungi setiap vertex dan edge sekali

   b) Kompleksitas Ruang:
      - Space Complexity: O(V)
      - Penjelasan     : Membutuhkan stack untuk rekursif dan visited set

   c) Karakteristik:
      - Complete       : Ya (menemukan semua reachable nodes)
      - Optimal        : Tidak (tidak selalu menemukan path terpendek)
      - Strategy       : Depth-first (mendalam)

   d) Hasil Pengukuran:
      - Perbandingan   : 19 kali
      - Node dikunjungi: 7 node

   e) Path Pencarian:
      - Path lengkap   : a1 -> a2 -> a4 -> a7 -> a8
      - Hasil          : TARGET DITEMUKAN

   f) Kelebihan:
      + Memori lebih rendah untuk graf sparse
      + Baik untuk mencari path tertentu
      + Implementasi sederhana dengan rekursi
      + Cocok untuk graf dalam

   g) Kekurangan:
      - Tidak menjamin path terpendek
      - Bisa terjebak dalam graf yang sangat dalam
      - Tidak optimal untuk graf sangat lebar

======================================================================
                     SOAL 2: BREADTH-FIRST SEARCH
======================================================================

1. DESKRIPSI ALGORITMA
   ------------------------------------------------------------------
   Breadth-First Search (BFS) adalah algoritma traversal graf yang
   menggunakan pendekatan melebar. Algoritma ini menjelajahi semua
   tetangga pada level yang sama sebelum ke level berikutnya.
   BFS menggunakan struktur data queue.

2. GRAF YANG DIGUNAKAN
   ------------------------------------------------------------------
   Graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8
   Hubungan antar node sama seperti DFS

   MEMBANGUN GRAF:
   ------------------------------------------------------------------
   Membuat graf dengan 8 node: a1, a2, a3, a4, a5, a6, a7, a8

   Struktur Graf:
   a1 terhubung ke: a2, a3
   a2 terhubung ke: a1, a4, a5
   a3 terhubung ke: a1, a6
   a4 terhubung ke: a2, a7
   a5 terhubung ke: a2, a8
   a6 terhubung ke: a3, a7
   a7 terhubung ke: a4, a6, a8
   a8 terhubung ke: a5, a7

   VISUALISASI GRAF:
   ------------------------------------------------------------------

       a1
      /  \
    a2    a3
   / \    |
 a4  a5  a6
  \   \   |
   a7---a8

   Keterangan:
   - Garis menunjukkan hubungan antar node
   - BFS akan menjelajahi level per level (melebar)

3. INPUT PENCARIAN
   ------------------------------------------------------------------
   Masukkan node awal (a1-a8): a1
   Masukkan node target (a1-a8): a8

4. PROSES PENCARIAN BFS
   ------------------------------------------------------------------

   PROSES PENCARIAN BFS:
   ------------------------------------------------------------------
   Node awal: a1
   Node target: a8

   Memulai pencarian dari node: a1

   Mengunjungi node: a1
   Queue saat ini: []
   Path saat ini:

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| (1)  0    0    0    0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a1 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a2, a3
   → Menambahkan tetangga (kiri) ke queue: a2
   → Menambahkan tetangga (kanan) ke queue: a3

   Mengunjungi node: a2
   Queue saat ini: [a3]
   Path saat ini: a1

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    (1)  0    0    0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a2 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a1, a4, a5
   ✗ Tetangga (kiri) a1 sudah di-queue atau dikunjungi, skip
   → Menambahkan tetangga (tengah) ke queue: a4
   → Menambahkan tetangga (kanan) ke queue: a5

   Mengunjungi node: a3
   Queue saat ini: [a4, a5]
   Path saat ini: a1 -> a2

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    (1)  0    0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a3 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a1, a6
   ✗ Tetangga (kiri) a1 sudah di-queue atau dikunjungi, skip
   → Menambahkan tetangga (kanan) ke queue: a6

   Mengunjungi node: a4
   Queue saat ini: [a5, a6]
   Path saat ini: a1 -> a2 -> a3

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    (1)  0    0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a4 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a2, a7
   ✗ Tetangga (kiri) a2 sudah di-queue atau dikunjungi, skip
   → Menambahkan tetangga (kanan) ke queue: a7

   Mengunjungi node: a5
   Queue saat ini: [a6, a7]
   Path saat ini: a1 -> a2 -> a3 -> a4

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    1    (1)  0    0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a5 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a2, a8
   ✗ Tetangga (kiri) a2 sudah di-queue atau dikunjungi, skip
   → Menambahkan tetangga (kanan) ke queue: a8

   Mengunjungi node: a6
   Queue saat ini: [a7, a8]
   Path saat ini: a1 -> a2 -> a3 -> a4 -> a5

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    1    1    (1)  0    0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a6 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a3, a7
   ✗ Tetangga (kiri) a3 sudah di-queue atau dikunjungi, skip
   ✗ Tetangga (kanan) a7 sudah di-queue atau dikunjungi, skip

   Mengunjungi node: a7
   Queue saat ini: [a8]
   Path saat ini: a1 -> a2 -> a3 -> a4 -> a5 -> a6

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    1    1    1    (1)  0
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   a7 bukan target, menambahkan tetangga ke queue...
   Tetangga yang tersedia: a4, a6, a8
   ✗ Tetangga (kiri) a4 sudah di-queue atau dikunjungi, skip
   ✗ Tetangga (tengah) a6 sudah di-queue atau dikunjungi, skip
   ✗ Tetangga (kanan) a8 sudah di-queue atau dikunjungi, skip

   Mengunjungi node: a8
   Queue saat ini: []
   Path saat ini: a1 -> a2 -> a3 -> a4 -> a5 -> a6 -> a7

   METRICS TABLE (Runtime):
   ------------------------------------------------------------------
   Node  | a1   a2   a3   a4   a5   a6   a7   a8
   ------------------------------------------------------------------
   Status| 1    1    1    1    1    1    1    (1)
   ------------------------------------------------------------------
   Keterangan: 1 = Visited, 0 = Not visited, (1) = Current node
   ✓ TARGET DITEMUKAN: a8

   HASIL PENCARIAN:
   ------------------------------------------------------------------
   Target 'a8' DITEMUKAN
   Path yang ditempuh: a1 -> a2 -> a3 -> a4 -> a5 -> a6 -> a7 -> a8
   Jumlah node dikunjungi: 8
   Jumlah perbandingan: 32

   FINAL METRICS TABLE:
   ------------------------------------------------------------------
        | 0    1    2    3    4    5    6    7
   ------------------------------------------------------------------
   a1   | 0    1    1    0    0    0    0    0      <- Visited
   a2   | 1    0    0    1    1    0    0    0      <- Visited
   a3   | 1    0    0    0    0    1    0    0      <- Visited
   a4   | 0    1    0    0    0    0    1    0      <- Visited
   a5   | 0    1    0    0    0    0    0    1      <- Visited
   a6   | 0    0    1    0    0    0    1    0      <- Visited
   a7   | 0    0    0    1    0    1    0    1      <- Visited
   a8   | 0    0    0    0    1    0    1    0      <- Visited
   ------------------------------------------------------------------
   Adjacency Matrix with Visited Markers
   Total nodes visited: 8/8
   Search path: a1 -> a2 -> a3 -> a4 -> a5 -> a6 -> a7 -> a8

5. HASIL PENCARIAN BFS
   ------------------------------------------------------------------

   a) Kompleksitas Waktu:
      - Best Case      : O(V + E)
      - Average Case   : O(V + E)
      - Worst Case     : O(V + E)
      - Penjelasan     : V = jumlah vertex, E = jumlah edge
                         BFS mengunjungi setiap vertex dan edge sekali

   b) Kompleksitas Ruang:
      - Space Complexity: O(V)
      - Penjelasan     : Membutuhkan queue dan visited set

   c) Karakteristik:
      - Complete       : Ya (menemukan semua reachable nodes)
      - Optimal        : Ya (menemukan path terpendek untuk unweighted graf)
      - Strategy       : Breadth-first (melebar)

   d) Hasil Pengukuran:
      - Perbandingan   : 32 kali
      - Node dikunjungi: 8 node

   e) Path Pencarian:
      - Path lengkap   : a1 -> a2 -> a3 -> a4 -> a5 -> a6 -> a7 -> a8
      - Hasil          : TARGET DITEMUKAN

   f) Kelebihan:
      + Menjamin path terpendek (unweighted graf)
      + Baik untuk mencari node terdekat
      + Tidak terjebak dalam graf dalam
      + Cocok untuk graf lebar

   g) Kekurangan:
      - Memori lebih tinggi untuk graf lebar
      - Tidak efisien untuk graf sangat dalam
      - Memerlukan queue tambahan

======================================================================
                           Program Selesai
                            Terima Kasih!
======================================================================
```

---

## Algorithm Analysis

### 1. Depth-First Search (DFS)

**Algorithm Concept:**
- **Type**: Graph traversal algorithm
- **Strategy**: Depth-first exploration
- **Data Structure**: Stack (implemented via recursion)

**How It Works:**
1. **Start**: Begin at the starting node
2. **Explore**: Go as deep as possible along each branch before backtracking
3. **Track**: Keep track of visited nodes to avoid cycles
4. **Backtrack**: Return to previous node when dead-end is reached

**Graph Structure Used:**
```
    a1
   /  \
 a2    a3
/ \    |
a4  a5  a6
 \   \   |
  a7---a8
```

**Edge Connections:**
- a1 ↔ a2, a1 ↔ a3
- a2 ↔ a4, a2 ↔ a5  
- a3 ↔ a6
- a4 ↔ a7
- a5 ↔ a8
- a6 ↔ a7
- a7 ↔ a8

**Space Requirements:**
- **Space Complexity**: O(V)
  - Requires stack for recursion and visited set
  - Maximum depth = V in worst case

**Actual Performance (a1 → a8):**
```
Path: a1 → a2 → a4 → a7 → a8
- Nodes visited: 7
- Comparisons: 19
- Path length: 5 nodes (optimal for this graph)
```

**Characteristics:**
- **Complete**: Yes (finds all reachable nodes)
- **Optimal**: No (doesn't guarantee shortest path)
- **Memory Efficient**: Lower memory usage for sparse graphs
- **Implementation**: Simple recursive approach

**When to Use:**
- When memory is limited
- For finding any path (not necessarily shortest)
- When graph is very deep but narrow
- For maze-solving, puzzle solving

---

### 2. Breadth-First Search (BFS)

**Algorithm Concept:**
- **Type**: Graph traversal algorithm  
- **Strategy**: Breadth-first exploration
- **Data Structure**: Queue

**How It Works:**
1. **Start**: Begin at the starting node
2. **Level-by-Level**: Explore all neighbors at current depth before going deeper
3. **Queue**: Use queue to maintain order of exploration
4. **Track**: Keep track of visited nodes to avoid cycles

**Graph Structure Used:**
```
    a1
   /  \
 a2    a3
/ \    |
a4  a5  a6
 \   \   |
  a7---a8
```

**Space Requirements:**
- **Space Complexity**: O(V)
  - Requires queue and visited set
  - Maximum queue size = V in worst case

**Actual Performance (a1 → a8):**
```
Path: a1 → a2 → a3 → a4 → a5 → a6 → a7 → a8
- Nodes visited: 8
- Comparisons: 32
- Path length: 8 nodes (not shortest due to graph structure)
```

**Characteristics:**
- **Complete**: Yes (finds all reachable nodes)
- **Optimal**: Yes (guarantees shortest path for unweighted graphs)
- **Memory Intensive**: Higher memory usage for wide graphs
- **Predictable**: Consistent level-by-level exploration

**When to Use:**
- When shortest path is required
- For finding nearest neighbors
- When graph is wide but shallow
- For social networks, web crawling

---



**When to Choose Which:**
- **Choose DFS**: Memory constraints, any path acceptable, deep graphs
- **Choose BFS**: Shortest path required, wide graphs, network applications

---

## Program Features

### Comprehensive Implementation
- **Two graph search algorithms**: DFS and BFS
- **Performance metrics**: Runtime metrics table, final adjacency matrix
- **Detailed analysis**: In-depth explanation of both algorithms
- **Visual tracking**: Step-by-step metrics tables showing visited nodes

### Formatted Output
- Clear section headers and separators using UIUtil
- Structured presentation of algorithm steps
- Runtime metrics table showing visited nodes at each step
- Final metrics table showing complete adjacency matrix
- Performance measurement display

### Code Quality
- **Modular design**: Separate classes for each algorithm
- **Javadoc documentation**: Complete documentation for all classes and methods
- **Clean separation**: Library (lib) and application (app) packages
- **Reusable components**: Sorting classes can be used independently

### Performance Tracking
- Comparison count tracking
- Swap/operation counting
- Execution time measurement (nanoseconds and milliseconds)
- Statistical analysis output

---

## License

This project was created for learning purposes in the Data Structures course.
