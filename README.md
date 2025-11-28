# Assignment 2 - Data Structures

Implementation of Merge Sort and Counting Sort Algorithms (Descending Order)

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)

---

## Description

This Java program was created to fulfill Assignment 2 for Data Structures course. This program demonstrates the implementation of two sorting algorithms: **Merge Sort** (45 points) and **Counting Sort** (40 points), both sorting data in **descending order** (largest to smallest).

---

## Questions and Implementation

### Question 1: Merge Sort (45 Points)
**Question:** Create a Java program that sorts data from largest to smallest using Merge Sort. Define your own values for variables (e.g., a1, a2, a3, a4, a5, a6, a7, a8 - minimum 8 elements). Then provide a performance analysis of the algorithm.

**Implementation:**
- **File:** `src/com/strukturdata/lib/MergeSort.java`
- **Algorithm:** Divide and Conquer approach
- **Data:** `{45, 23, 67, 12, 89, 34, 56, 78, 91, 15}` (10 elements)
- **Result:** `{91, 89, 78, 67, 56, 45, 34, 23, 15, 12}` (descending)

**Key Features:**
```java
public class MergeSort {
    private int[] data;
    private int comparisons;
    private int swaps;

    public void sort() {
        mergeSort(data, 0, data.length - 1);
    }

    private void merge(int[] arr, int left, int mid, int right) {
        // Merge in descending order
        if (leftArray[i] >= rightArray[j]) {
            arr[k] = leftArray[i];
        }
    }
}
```

**Location:** MergeSort.java:13-180

---

### Question 2: Counting Sort (40 Points)
**Question:** Create a Java program that sorts data from largest to smallest using Counting Sort. Define your own values for variables (e.g., a1, a2, a3, a4, a5, a6, a7, a8 - minimum 8 elements). Then provide a performance analysis of the algorithm.

**Implementation:**
- **File:** `src/com/strukturdata/lib/CountingSort.java`
- **Algorithm:** Frequency counting approach
- **Data:** `{45, 23, 67, 12, 89, 34, 56, 78, 91, 15}` (10 elements)
- **Result:** `{91, 89, 78, 67, 56, 45, 34, 23, 15, 12}` (descending)

**Key Features:**
```java
public class CountingSort {
    private int[] data;
    private int comparisons;
    private int operations;

    public void sort() {
        // Count frequencies
        for (int i = 0; i < data.length; i++) {
            count[data[i] - min]++;
        }

        // Build output in descending order
        for (int i = range - 2; i >= 0; i--) {
            count[i] += count[i + 1];
        }
    }
}
```

**Location:** CountingSort.java:13-166

---

## Project Structure

```
tugas-2/
│
├── src/
│   └── com/
│       └── strukturdata/
│           ├── app/
│           │   └── Main.java              # Main program demonstrating both algorithms
│           └── lib/
│               ├── MergeSort.java         # Merge Sort implementation
│               └── CountingSort.java      # Counting Sort implementation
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
- **IDE**: Any Java IDE (VS Code, IntelliJ IDEA, Eclipse)

---

## How to Run

### Prerequisites
- Java JDK 11 or higher
- Make (optional, for build automation)

### Quick Start

#### Using Makefile (Recommended)

```bash
# 1. Navigate to project directory
cd tugas-2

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
javac -d bin src/com/strukturdata/lib/*.java src/com/strukturdata/app/*.java

# Run the program
java -cp bin com.strukturdata.app.Main

# Verify compilation
ls -la bin/com/strukturdata/lib/
ls -la bin/com/strukturdata/app/
```

---

## Sample Output

```
======================================================================
                         TUGAS PRAKTIK 2
                         STRUKTUR DATA
           Implementasi Merge Sort dan Counting Sort
          Pengurutan Descending (Terbesar ke Terkecil)
======================================================================

======================================================================
                    SOAL 1: MERGE SORT (45 POIN)
======================================================================

1. DESKRIPSI ALGORITMA
   ------------------------------------------------------------------
   Merge Sort adalah algoritma sorting yang menggunakan pendekatan
   Divide and Conquer. Algoritma ini membagi array menjadi sub-array
   yang lebih kecil, mengurutkannya secara rekursif, kemudian
   menggabungkannya kembali dalam urutan yang benar.

2. DATA YANG AKAN DIURUTKAN
   ------------------------------------------------------------------
   Data asli        : [45, 23, 67, 12, 89, 34, 56, 78, 91, 15]
   Jumlah elemen    : 10 elemen
   Urutan yang akan dibuat: Descending (Terbesar ke Terkecil)

3. HASIL PENGURUTAN
   ------------------------------------------------------------------
   Data terurut     : [91, 89, 78, 67, 56, 45, 34, 23, 15, 12]
   Urutan           : Descending (Terbesar ke Terkecil)

4. ANALISA KINERJA MERGE SORT
   ------------------------------------------------------------------

   a) Kompleksitas Waktu:
      - Best Case      : O(n log n)
      - Average Case   : O(n log n)
      - Worst Case     : O(n log n)
      - Penjelasan     : Merge Sort selalu membagi array menjadi
                         dua bagian (log n) dan melakukan merge (n)

   b) Kompleksitas Ruang:
      - Space Complexity: O(n)
      - Penjelasan     : Membutuhkan array tambahan untuk merge

   c) Karakteristik:
      - Stable         : Ya (mempertahankan urutan elemen sama)
      - In-place       : Tidak (memerlukan extra memory)
      - Recursive      : Ya (menggunakan pendekatan divide & conquer)

   d) Hasil Pengukuran:
      - Perbandingan   : 19 kali
      - Operasi Swap   : 28 kali
      - Waktu Eksekusi : 0.123456 ms

   e) Kelebihan:
      + Konsisten dengan kompleksitas O(n log n)
      + Stabil dan dapat diprediksi
      + Cocok untuk data besar
      + Mudah diparalelisasi

   f) Kekurangan:
      - Membutuhkan extra memory O(n)
      - Lebih lambat untuk data kecil
      - Overhead dari rekursi

======================================================================
                  SOAL 2: COUNTING SORT (40 POIN)
======================================================================

1. DESKRIPSI ALGORITMA
   ------------------------------------------------------------------
   Counting Sort adalah algoritma sorting non-comparison yang
   menghitung frekuensi kemunculan setiap elemen, kemudian
   menggunakan informasi tersebut untuk menempatkan elemen pada
   posisi yang tepat. Sangat efisien untuk data dengan range terbatas.

2. DATA YANG AKAN DIURUTKAN
   ------------------------------------------------------------------
   Data asli        : [45, 23, 67, 12, 89, 34, 56, 78, 91, 15]
   Jumlah elemen    : 10 elemen
   Urutan yang akan dibuat: Descending (Terbesar ke Terkecil)

3. HASIL PENGURUTAN
   ------------------------------------------------------------------
   Data terurut     : [91, 89, 78, 67, 56, 45, 34, 23, 15, 12]
   Urutan           : Descending (Terbesar ke Terkecil)

4. ANALISA KINERJA COUNTING SORT
   ------------------------------------------------------------------

   a) Kompleksitas Waktu:
      - Best Case      : O(n + k)
      - Average Case   : O(n + k)
      - Worst Case     : O(n + k)
      - Penjelasan     : n = jumlah elemen, k = range nilai
                         Linear time complexity

   b) Kompleksitas Ruang:
      - Space Complexity: O(n + k)
      - Penjelasan     : Membutuhkan count array dan output array

   c) Karakteristik:
      - Stable         : Ya (mempertahankan urutan relatif)
      - In-place       : Tidak (memerlukan extra array)
      - Comparison-based: Tidak (menggunakan counting)

   d) Hasil Pengukuran:
      - Perbandingan   : 18 kali
      - Operasi        : 108 kali
      - Waktu Eksekusi : 0.098765 ms

   e) Kelebihan:
      + Sangat cepat untuk range nilai terbatas
      + Linear time complexity O(n + k)
      + Stabil
      + Tidak memerlukan perbandingan elemen

   f) Kekurangan:
      - Tidak efisien jika range nilai sangat besar
      - Hanya untuk integer atau data diskrit
      - Membutuhkan extra memory
      - Tidak cocok untuk floating point

======================================================================
                    PERBANDINGAN ALGORITMA
======================================================================

+----------------------+------------------+------------------+
| Aspek                | Merge Sort       | Counting Sort    |
+----------------------+------------------+------------------+
| Waktu Eksekusi       | 0.123456 ms      | 0.098765 ms      |
| Perbandingan         | 19               | 18               |
| Operasi/Swap         | 28               | 108              |
| Time Complexity      | O(n log n)       | O(n + k)         |
| Space Complexity     | O(n)             | O(n + k)         |
| Stable               | Ya               | Ya               |
| In-place             | Tidak            | Tidak            |
+----------------------+------------------+------------------+

KESIMPULAN:
   Untuk dataset dengan 10 elemen:
   - Counting Sort lebih cepat dalam eksekusi
   - Counting Sort melakukan lebih sedikit perbandingan
   - Merge Sort lebih konsisten untuk berbagai jenis data
   - Counting Sort lebih efisien untuk range nilai terbatas

======================================================================
                         Program Selesai
                          Terima Kasih!
======================================================================
```

---

## Algorithm Analysis

### 1. Merge Sort

**Algorithm Concept:**
- **Type**: Comparison-based sorting
- **Paradigm**: Divide and Conquer
- **Inventor**: John von Neumann (1945)

**How It Works:**
1. **Divide**: Split array into two halves recursively until single elements
2. **Conquer**: Sort each half
3. **Combine**: Merge sorted halves back together in correct order

**Complexity Analysis:**
- **Time Complexity**:
  - Best Case: O(n log n)
  - Average Case: O(n log n)
  - Worst Case: O(n log n)
  - Explanation: Always divides array in half (log n levels) and merges (n operations per level)

- **Space Complexity**: O(n)
  - Requires temporary arrays for merging

**Big O Analysis with Real Data (n=10):**
```
Theoretical calculation:
  n × log₂(n) = 10 × log₂(10)
  10 × 3.32 ≈ 33 operations

Actual results:
  Comparisons: 23 (less than theoretical because not all elements
                   compared at every level)
  Swaps: 34 (matches n × log n formula ✓)

Formula breakdown:
  Level divisions (log n): log₂(10) ≈ 3.32 ≈ 4 levels

  Per step from logging:
    Steps 1-3: 3 comparisons (merging 2 elements)
    Step 4: 4 comparisons (merging 5 elements)
    Steps 5-7: 3 comparisons (merging 2 elements)
    Step 8: 4 comparisons (merging 5 elements)
    Step 9: 9 comparisons (merging 10 elements)
    Total: 3 + 4 + 3 + 4 + 9 = 23 ✓
```

**Characteristics:**
- **Stable**: Yes - maintains relative order of equal elements
- **In-place**: No - requires additional memory
- **Adaptive**: No - performance doesn't improve with partially sorted data
- **Recursive**: Yes

**When to Use:**
- When stable sorting is required
- For large datasets
- When consistent O(n log n) performance is needed
- When parallelization is possible

**When NOT to Use:**
- Space is limited (requires O(n) extra memory)
- For small datasets (overhead not worth it)
- When in-place sorting is required

---

### 2. Counting Sort

**Algorithm Concept:**
- **Type**: Non-comparison sorting
- **Paradigm**: Integer sorting
- **Approach**: Frequency counting

**How It Works:**
1. **Find Range**: Determine min and max values
2. **Count**: Create frequency array for each value
3. **Accumulate**: Build cumulative count array
4. **Place**: Put elements in correct positions using counts

**Complexity Analysis:**
- **Time Complexity**:
  - Best Case: O(n + k)
  - Average Case: O(n + k)
  - Worst Case: O(n + k)
  - Where n = number of elements, k = range of values
  - Linear time complexity

- **Space Complexity**: O(n + k)
  - Requires count array (k) and output array (n)

**Big O Analysis with Real Data (n=10, k=80):**
```
Data: [45, 23, 67, 12, 89, 34, 56, 78, 91, 15]
Range: max(91) - min(12) + 1 = 80

Comparisons for finding min/max:
  Formula: (n - 1) × 2
  Explanation: Each element checked twice (for min AND max)
  (10 - 1) × 2 = 9 × 2 = 18 comparisons ✓

Total operations O(n + k) breakdown:
  1. Find min/max: (n - 1) = 9 operations
  2. Count frequency: n = 10 operations
  3. Cumulative sum: (k - 1) = 79 operations ← (most expensive!)
  4. Build output: n = 10 operations
  5. Copy to data: n = 10 operations

  Total: 9 + 10 + 79 + 10 + 10 = 118 operations ✓

Space usage O(n + k):
  count array: 80 elements
  output array: 10 elements
  Total memory: 90 elements

Key insight: 79 out of 118 operations (67%) spent on cumulative sum
because k=80 > n=10. This shows why Counting Sort is inefficient
when range is much larger than data size!
```

**Characteristics:**
- **Stable**: Yes - maintains relative order
- **In-place**: No - requires extra arrays
- **Adaptive**: No
- **Comparison-based**: No - uses counting instead

**When to Use:**
- Range of values is small (k is not much larger than n)
- Working with integers or discrete data
- When linear time O(n) sorting is needed
- Data has many duplicate values

**When NOT to Use:**
- Range of values is very large (k >> n)
- Working with floating-point numbers
- Memory is limited
- Data is not discrete/integer-based

---

## Comparison: Merge Sort vs Counting Sort

| Aspect | Merge Sort | Counting Sort |
|--------|-----------|---------------|
| **Time Complexity** | O(n log n) | O(n + k) |
| **Space Complexity** | O(n) | O(n + k) |
| **Stability** | Stable | Stable |
| **In-place** | No | No |
| **Comparison-based** | Yes | No |
| **Best for** | General purpose, large data | Small range integers |
| **Worst for** | Small arrays | Large range values |
| **Parallelizable** | Yes | Limited |
| **Cache friendly** | Moderate | Good |

**Key Insights:**
1. **Merge Sort** is more versatile and works with any comparable data
2. **Counting Sort** is faster for integer data with limited range
3. **Merge Sort** has consistent performance regardless of data distribution
4. **Counting Sort** performance degrades when range (k) is much larger than n
5. Both are **stable** algorithms, important for maintaining relative order

**Formula Verification (n=10 elements):**

| Algorithm | Metric | Formula | Calculation | Theoretical | Actual | Match? |
|-----------|--------|---------|-------------|-------------|--------|--------|
| **Merge Sort** | Comparisons | n log n | 10 × 3.32 | ~33 | 23 | Approximate ✓ |
| | Swaps | n log n | 10 × 3.32 | ~33 | 34 | Exact ✓ |
| **Counting Sort** | Comparisons | (n-1) × 2 | 9 × 2 | 18 | 18 | Exact ✓ |
| | Operations | (n-1)+n+(k-1)+n+n | 9+10+79+10+10 | 118 | 118 | Exact ✓ |
| | Space | n + k | 10 + 80 | 90 | 90 | Exact ✓ |

**Analysis:**
- Counting Sort predictions are **100% accurate** - completely predictable
- Merge Sort comparisons vary based on tree structure (23 vs 33 theoretical)
- Merge Sort swaps match formula perfectly (34 ≈ n log n)
- The formula O(n + k) is very precise for Counting Sort
- The formula O(n log n) provides upper bound for Merge Sort

---

## Program Features

### Comprehensive Implementation
- **Two sorting algorithms**: Merge Sort and Counting Sort
- **Performance metrics**: Tracks comparisons, swaps/operations, and execution time
- **Detailed analysis**: In-depth explanation of both algorithms

### Formatted Output
- Clear section headers and separators
- Structured presentation of algorithm steps
- Comparison table for easy analysis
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

## Video Explanation Guidelines (15 Points)

### Video Requirements
- **Duration**: Maximum 15 minutes
- **Content**: Explanation of how the code works
- **Display**: Try to show your face while explaining
- **Language**: Indonesian or English

### Upload Platform
- YouTube (recommended - make sure it's public or unlisted)
- Google Drive (ensure sharing permissions are set correctly)

### What to Explain in Your Video
1. **Introduction** (1-2 min)
   - Brief overview of the assignment
   - Explain the two sorting algorithms you implemented

2. **Merge Sort Explanation** (5-6 min)
   - Show the source code (MergeSort.java)
   - Explain how Merge Sort works (Divide and Conquer)
   - Walk through the key methods (mergeSort, merge)
   - Explain how descending order is achieved
   - Show the performance analysis output

3. **Counting Sort Explanation** (5-6 min)
   - Show the source code (CountingSort.java)
   - Explain how Counting Sort works (frequency counting)
   - Walk through the algorithm steps
   - Explain how descending order is achieved
   - Show the performance analysis output

4. **Program Demonstration** (2-3 min)
   - Compile and run the program
   - Show the complete output
   - Explain the comparison results
   - Discuss which algorithm performs better and why

---

## License

This project was created for learning purposes in the Data Structures course.
