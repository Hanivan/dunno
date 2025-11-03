# Assignment 1 - Data Structures

Demonstration of various data types and data structures in Java

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)

---

## Description

This Java program was created to fulfill Assignment 1 for Data Structures course. This program demonstrates understanding of various data types and basic data structures in Java, including primitive variables, String, one-dimensional arrays, two-dimensional arrays, and LinkedList.

---

## Questions and Implementation

### Question 1: Integer Variable (15 Points)
**Question:** Create a variable declaration with integer data type named 'StrukturBaris'

**Implementation:**
```java
int StrukturBaris;
StrukturBaris = 10;
```

**Location:** Main.java:17-18

---

### Question 2: String Variable (15 Points)
**Question:** Create a variable declaration with string data type named 'KataBaru' containing the text 'Deklarasi tipe data String'

**Implementation:**
```java
String KataBaru = "Deklarasi tipe data String";
```

**Location:** Main.java:31

---

### Question 3: One-Dimensional Array (15 Points)
**Question:** Create a one-dimensional array declaration named 'empatAngka', with integer data type, containing numbers (07, 10, 20, 23)

**Implementation:**
```java
int[] empatAngka = {07, 10, 20, 23};
```

**Location:** Main.java:43

---

### Question 4: Two-Dimensional Array (20 Points)
**Question:** Create a two-dimensional array declaration named 'Angka', with String data type, consisting of three rows and three columns, filled with the following numbers (1, 3, 5, 14, 19, 20, 22, 27, 29)

**Implementation:**
```java
String[][] Angka = {
    {"1", "3", "5"},
    {"14", "19", "20"},
    {"22", "27", "29"}
};
```

**Location:** Main.java:58-62

---

### Question 5: LinkedList (20 Points)
**Question:** Create a linked list declaration named 'listAngka' containing the list (22, 19, 44, 60, 72)

**Implementation:**
```java
LinkedList<Integer> listAngka = new LinkedList<>();
listAngka.add(22);
listAngka.add(19);
listAngka.add(44);
listAngka.add(60);
listAngka.add(72);
```

**Location:** Main.java:104-110

---

## Project Structure

```
tugas-1/
│
├── src/
│   └── com/
│       └── strukturdata/
│           └── app/
│               └── Main.java           # Main program with all implementations
│
├── bin/                                # Compiled files
├── Makefile                            # Build & run automation
├── strukturdata                        # Executable file (after make exec)
├── .gitignore                          # Git ignore configuration
└── README.md                           # This documentation
```

---

## Technology

- **Language**: Java 11+ (Tested: Java 25.0.1)
- **Build Tool**: Make
- **Package**: `com.strukturdata.app`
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
cd tugas-1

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
# Compile source file
javac -d bin src/com/strukturdata/app/*.java

# Run the program
java -cp bin com.strukturdata.app.Main

# Verify compilation
ls -la bin/com/strukturdata/app/
```

---

## Sample Output

```
============================================================
                      TUGAS PRAKTIK 1
                      STRUKTUR DATA
      Demonstrasi Tipe Data dan Struktur Data dalam Java
============================================================

1. DEKLARASI VARIABEL INTEGER
   ==================================================
   Nama variabel    : StrukturBaris
   Tipe data        : int (integer)
   Nilai            : 10
   Penjelasan       : Variabel integer untuk menyimpan
                      bilangan bulat

2. DEKLARASI VARIABEL STRING
   ==================================================
   Nama variabel    : KataBaru
   Tipe data        : String
   Nilai            : "Deklarasi tipe data String"
   Panjang karakter : 27 karakter

3. DEKLARASI ARRAY SATU DIMENSI
   ==================================================
   Nama array       : empatAngka
   Tipe data        : int[] (array integer)
   Jumlah elemen    : 4 elemen
   Isi array        :
     - Index [0]      : 7
     - Index [1]      : 10
     - Index [2]      : 20
     - Index [3]      : 23

4. DEKLARASI ARRAY DUA DIMENSI
   ==================================================
   Nama array       : Angka
   Tipe data        : String[][] (array String 2D)
   Dimensi          : 3 baris x 3 kolom
   Isi array        :

   +---------+---------+---------+---------+
   |         | Kolom 0 | Kolom 1 | Kolom 2 |
   +---------+---------+---------+---------+
   | Baris 0 | 1       | 3       | 5       |
   | Baris 1 | 14      | 19      | 20      |
   | Baris 2 | 22      | 27      | 29      |
   +---------+---------+---------+---------+

   Detail per elemen:
     - Angka[0][0]  : 1
     - Angka[0][1]  : 3
     - Angka[0][2]  : 5
     - Angka[1][0]  : 14
     - Angka[1][1]  : 19
     - Angka[1][2]  : 20
     - Angka[2][0]  : 22
     - Angka[2][1]  : 27
     - Angka[2][2]  : 29

5. DEKLARASI LINKED LIST
   ==================================================
   Nama list        : listAngka
   Tipe data        : LinkedList<Integer>
   Jumlah elemen    : 5 elemen
   Isi LinkedList   : [22, 19, 44, 60, 72]

   Detail per elemen:
     - Index [0]      : 22
     - Index [1]      : 19
     - Index [2]      : 44
     - Index [3]      : 60
     - Index [4]      : 72

   Operasi LinkedList:
     - Elemen pertama : 22
     - Elemen terakhir: 72
     - Apakah ada 44? : true

============================================================
                         RINGKASAN
============================================================

  Tugas ini telah mendemonstrasikan 5 soal:
  1. Variabel Integer    : StrukturBaris = 10
  2. Variabel String     : KataBaru = "Deklarasi tipe data String"
  3. Array 1D            : empatAngka = {07, 10, 20, 23}
  4. Array 2D            : Angka (3x3) dengan 9 elemen
  5. LinkedList          : listAngka dengan 5 elemen

============================================================
                      Program Selesai
                       Terima Kasih!
============================================================
```

---

## Implemented Concepts

### 1. Primitive Data Types
- **Integer (int)**: Stores whole numbers
- Example: `int StrukturBaris = 10;`

### 2. Reference Data Types
- **String**: Stores text/characters
- Example: `String KataBaru = "Deklarasi tipe data String";`

### 3. One-Dimensional Arrays
- Collection of elements with the same data type in a single row
- Example: `int[] empatAngka = {07, 10, 20, 23};`
- Access: `empatAngka[index]`

### 4. Two-Dimensional Arrays
- Array of arrays (matrix/table)
- Example: `String[][] Angka = {{"1", "3", "5"}, ...};`
- Access: `Angka[row][column]`

### 5. LinkedList
- Collection framework for storing dynamic lists
- Import: `java.util.LinkedList`
- Operations: `add()`, `get()`, `getFirst()`, `getLast()`, `contains()`

---

## Program Features

### Formatted Output
- Attractive header and footer
- Table for 2D array visualization
- Detailed elements for each data structure

### Complete Demonstration
- Each question is displayed with explanation
- Shows data type, variable name, and value
- Example operations for LinkedList

### Code Documentation
- Javadoc comments for classes and methods
- Inline comments for explanation
- Code references for implementation location

---

## Video Explanation Guidelines

### Video Format (15 Points)
- **Duration**: Maximum 15 minutes
- **Content**: Explanation of how the code works
- **Display**: Try to show your face while explaining

### Upload Platform
- YouTube (recommended)
- Google Drive

### What to Explain
1. Project structure and files
2. Explanation of each question (1-5)
3. How to declare each variable/data structure
4. How to run the program
5. Program output explanation

### Video Link
[Insert YouTube/Google Drive link here after upload]

---

## Submission

### Submission Format
1. **Source Code File**: This `.java` file
2. **Video Link**: YouTube/Google Drive link
3. **Format**: Combine into 1 PDF file

### PDF Template
```
ASSIGNMENT 1 - DATA STRUCTURES
Name: [Full Name]
Student ID: [Student ID Number]

1. SOURCE CODE
   [Paste source code or screenshot]

2. VIDEO EXPLANATION LINK
   [YouTube/Google Drive Link]

3. OUTPUT SCREENSHOT
   [Screenshot of running program]
```

---

## License

This project was created for learning purposes in the Data Structures course.

---

## Contact

For further questions, please contact the Data Structures course tutor.
