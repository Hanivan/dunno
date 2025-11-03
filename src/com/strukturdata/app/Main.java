package com.strukturdata.app;

import java.util.LinkedList;

/**
 * Tugas Praktik 1 - Struktur Data
 * Demonstrasi berbagai tipe data dan struktur data dalam Java
 *
 * @author Hanivan Rizky S
 */
public class Main {

    public static void main(String[] args) {
        // Tampilkan header
        tampilkanHeader();

        // ============================================================
        // SOAL 1: Deklarasi variabel tipe data integer (15 Poin)
        // ============================================================
        System.out.println("\n1. DEKLARASI VARIABEL INTEGER");
        System.out.println("   " + "=".repeat(50));

        int StrukturBaris;
        StrukturBaris = 10;

        System.out.println("   Nama variabel    : StrukturBaris");
        System.out.println("   Tipe data        : int (integer)");
        System.out.println("   Nilai            : " + StrukturBaris);
        System.out.println("   Penjelasan       : Variabel integer untuk menyimpan");
        System.out.println("                      bilangan bulat");

        // ============================================================
        // SOAL 2: Deklarasi variabel tipe data String (15 Poin)
        // ============================================================
        System.out.println("\n2. DEKLARASI VARIABEL STRING");
        System.out.println("   " + "=".repeat(50));

        String KataBaru = "Deklarasi tipe data String";

        System.out.println("   Nama variabel    : KataBaru");
        System.out.println("   Tipe data        : String");
        System.out.println("   Nilai            : \"" + KataBaru + "\"");
        System.out.println("   Panjang karakter : " + KataBaru.length() + " karakter");

        // ============================================================
        // SOAL 3: Deklarasi array 1 dimensi (15 Poin)
        // ============================================================
        System.out.println("\n3. DEKLARASI ARRAY SATU DIMENSI");
        System.out.println("   " + "=".repeat(50));

        int[] empatAngka = { 07, 10, 20, 23 };

        System.out.println("   Nama array       : empatAngka");
        System.out.println("   Tipe data        : int[] (array integer)");
        System.out.println("   Jumlah elemen    : " + empatAngka.length + " elemen");
        System.out.println("   Isi array        : ");
        for (int i = 0; i < empatAngka.length; i++) {
            System.out.println("     - Index [" + i + "]      : " + empatAngka[i]);
        }

        // ============================================================
        // SOAL 4: Deklarasi array 2 dimensi (20 Poin)
        // ============================================================
        System.out.println("\n4. DEKLARASI ARRAY DUA DIMENSI");
        System.out.println("   " + "=".repeat(50));

        String[][] Angka = {
                { "1", "3", "5" },
                { "14", "19", "20" },
                { "22", "27", "29" }
        };

        System.out.println("   Nama array       : Angka");
        System.out.println("   Tipe data        : String[][] (array String 2D)");
        System.out.println("   Dimensi          : " + Angka.length + " baris x " +
                Angka[0].length + " kolom");
        System.out.println("   Isi array        : ");
        System.out.println();

        // Tampilkan dalam bentuk tabel
        System.out.println("   +---------+---------+---------+---------+");
        System.out.println("   |         | Kolom 0 | Kolom 1 | Kolom 2 |");
        System.out.println("   +---------+---------+---------+---------+");

        for (int i = 0; i < Angka.length; i++) {
            System.out.printf("   | Baris %d ", i);
            for (int j = 0; j < Angka[i].length; j++) {
                System.out.printf("| %-7s ", Angka[i][j]);
            }
            System.out.println("|");
        }
        System.out.println("   +---------+---------+---------+---------+");

        // Tampilkan detail per elemen
        System.out.println("\n   Detail per elemen:");
        for (int i = 0; i < Angka.length; i++) {
            for (int j = 0; j < Angka[i].length; j++) {
                System.out.println("     - Angka[" + i + "][" + j + "]  : " + Angka[i][j]);
            }
        }

        // ============================================================
        // SOAL 5: Deklarasi LinkedList (20 Poin)
        // ============================================================
        System.out.println("\n5. DEKLARASI LINKED LIST");
        System.out.println("   " + "=".repeat(50));

        LinkedList<Integer> listAngka = new LinkedList<>();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);

        System.out.println("   Nama list        : listAngka");
        System.out.println("   Tipe data        : LinkedList<Integer>");
        System.out.println("   Jumlah elemen    : " + listAngka.size() + " elemen");
        System.out.println("   Isi LinkedList   : " + listAngka);
        System.out.println();
        System.out.println("   Detail per elemen:");
        for (int i = 0; i < listAngka.size(); i++) {
            System.out.println("     - Index [" + i + "]      : " + listAngka.get(i));
        }

        // Demonstrasi operasi LinkedList
        System.out.println("\n   Operasi LinkedList:");
        System.out.println("     - Elemen pertama : " + listAngka.getFirst());
        System.out.println("     - Elemen terakhir: " + listAngka.getLast());
        System.out.println("     - Apakah ada 44? : " + listAngka.contains(44));

        // ============================================================
        // RINGKASAN
        // ============================================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                         RINGKASAN");
        System.out.println("=".repeat(60));
        System.out.println();
        System.out.println("  Tugas ini telah mendemonstrasikan 5 soal:");
        System.out.println("  1. Variabel Integer    : StrukturBaris = " + StrukturBaris);
        System.out.println("  2. Variabel String     : KataBaru = \"" + KataBaru + "\"");
        System.out.println("  3. Array 1D            : empatAngka = {07, 10, 20, 23}");
        System.out.println("  4. Array 2D            : Angka (3x3) dengan 9 elemen");
        System.out.println("  5. LinkedList          : listAngka dengan 5 elemen");
        System.out.println();
        System.out.println("=".repeat(60));

        tampilkanFooter();
    }

    /**
     * Menampilkan header aplikasi
     */
    private static void tampilkanHeader() {
        System.out.println("=".repeat(60));
        System.out.println(center("TUGAS PRAKTIK 1", 60));
        System.out.println(center("STRUKTUR DATA", 60));
        System.out.println(center("Demonstrasi Tipe Data dan Struktur Data dalam Java", 60));
        System.out.println("=".repeat(60));
    }

    /**
     * Menampilkan footer aplikasi
     */
    private static void tampilkanFooter() {
        System.out.println(center("Program Selesai", 60));
        System.out.println(center("Terima Kasih!", 60));
        System.out.println("=".repeat(60));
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
