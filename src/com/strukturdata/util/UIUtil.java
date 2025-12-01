package com.strukturdata.util;

/**
 * Class UIUtil - Utility untuk operasi UI/Display
 *
 * Berisi semua method yang berhubungan dengan tampilan/display
 * seperti menampilkan header, garis pemisah, dan centering text
 *
 * @author Hanivan Rizky S
 */
public class UIUtil {

    private static final int STANDARD_WIDTH = 70;
    private static final int INDENT_WIDTH = 3;

    /**
     * Menampilkan garis pemisah dengan karakter '='
     */
    public static void tampilkanGarisPemisah() {
        System.out.println("=".repeat(STANDARD_WIDTH));
    }

    /**
     * Menampilkan garis pemisah dengan indentasi
     */
    public static void tampilkanGarisPemisahIndent() {
        System.out.println(" ".repeat(INDENT_WIDTH) + "-".repeat(66));
    }

    /**
     * Menampilkan garis pemisah kecil dengan karakter '-'
     */
    public static void tampilkanGarisPemisahKecil() {
        System.out.println("-".repeat(STANDARD_WIDTH));
    }

    /**
     * Menampilkan header dengan format tertentu
     *
     * @param judul String - Judul yang akan ditampilkan di header
     */
    public static void tampilkanHeader(String judul) {
        tampilkanGarisPemisah();
        System.out.println(centerText(judul, STANDARD_WIDTH));
        tampilkanGarisPemisah();
    }

    /**
     * Menampilkan header dengan indentasi
     *
     * @param judul String - Judul yang akan ditampilkan
     */
    public static void tampilkanHeaderIndent(String judul) {
        System.out.println("\n" + " ".repeat(INDENT_WIDTH) + judul + ":");
        tampilkanGarisPemisahIndent();
    }

    /**
     * Membuat teks menjadi center-aligned
     *
     * @param text  String - Teks yang akan di-center
     * @param width int - Lebar total untuk centering
     * @return String - Teks yang sudah di-center dengan padding
     */
    public static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }

    /**
     * Menampilkan section header dengan nomor
     *
     * @param nomor int - Nomor section
     * @param judul String - Judul section
     */
    public static void tampilkanSectionHeader(int nomor, String judul) {
        System.out.println("\n" + nomor + ". " + judul);
        tampilkanGarisPemisahIndent();
    }

    /**
     * Menampilkan section header tanpa nomor
     *
     * @param judul String - Judul section
     */
    public static void tampilkanSectionHeader(String judul) {
        System.out.println("\n" + judul);
        tampilkanGarisPemisahIndent();
    }

    /**
     * Menampilkan pesan sukses dengan visual indicator
     *
     * @param pesan String - Pesan yang akan ditampilkan
     */
    public static void tampilkanPesanSukses(String pesan) {
        System.out.println(" ".repeat(INDENT_WIDTH) + "✓ " + pesan);
    }

    /**
     * Menampilkan pesan error dengan visual indicator
     *
     * @param pesan String - Pesan error yang akan ditampilkan
     */
    public static void tampilkanPesanError(String pesan) {
        System.out.println(" ".repeat(INDENT_WIDTH) + "✗ " + pesan);
    }

    /**
     * Menampilkan pesan info dengan visual indicator
     *
     * @param pesan String - Pesan info yang akan ditampilkan
     */
    public static void tampilkanPesanInfo(String pesan) {
        System.out.println(" ".repeat(INDENT_WIDTH) + "ℹ " + pesan);
    }

    /**
     * Menampilkan teks dengan indentasi
     *
     * @param teks String - Teks yang akan ditampilkan
     */
    public static void tampilkanDenganIndent(String teks) {
        System.out.println(" ".repeat(INDENT_WIDTH) + teks);
    }

    /**
     * Get standard separator line (dashes)
     *
     * @return String - Separator line
     */
    public static String getSeparatorLine() {
        return "-".repeat(STANDARD_WIDTH);
    }

    /**
     * Get indented separator line (dashes)
     *
     * @return String - Indented separator line
     */
    public static String getIndentedSeparatorLine() {
        return " ".repeat(INDENT_WIDTH) + "-".repeat(66);
    }

    /**
     * Get standard equals line
     *
     * @return String - Equals line
     */
    public static String getEqualsLine() {
        return "=".repeat(STANDARD_WIDTH);
    }

    /**
     * Format tabel header untuk metrics
     *
     * @param labels String[] - Array label untuk header
     * @return String - Header yang sudah diformat
     */
    public static String formatTableHeader(String[] labels) {
        StringBuilder sb = new StringBuilder();
        sb.append(" ".repeat(INDENT_WIDTH));
        for (String label : labels) {
            sb.append(String.format("%-5s ", label));
        }
        return sb.toString();
    }

    /**
     * Format tabel row untuk metrics
     *
     * @param label String - Label untuk row
     * @param values int[] - Array nilai untuk row
     * @return String - Row yang sudah diformat
     */
    public static String formatTableRow(String label, int[] values) {
        StringBuilder sb = new StringBuilder();
        sb.append(" ".repeat(INDENT_WIDTH));
        sb.append(String.format("%-6s| ", label));
        for (int value : values) {
            sb.append(String.format("%-5d ", value));
        }
        return sb.toString();
    }

    /**
     * Menampilkan header aplikasi
     *
     * @param judul String - Judul aplikasi
     * @param subJudul String - Sub judul aplikasi
     * @param deskripsi String - Deskripsi aplikasi
     */
    public static void tampilkanHeaderAplikasi(String judul, String subJudul, String deskripsi) {
        tampilkanGarisPemisah();
        System.out.println(centerText(judul, STANDARD_WIDTH));
        System.out.println(centerText(subJudul, STANDARD_WIDTH));
        System.out.println(centerText(deskripsi, STANDARD_WIDTH));
        tampilkanGarisPemisah();
    }

    /**
     * Menampilkan footer aplikasi
     */
    public static void tampilkanFooter() {
        System.out.println("\n" + "=".repeat(STANDARD_WIDTH));
        System.out.println(centerText("Program Selesai", STANDARD_WIDTH));
        System.out.println(centerText("Terima Kasih!", STANDARD_WIDTH));
        System.out.println("=".repeat(STANDARD_WIDTH));
    }

    /**
     * Get standard width untuk formatting
     *
     * @return int - Standard width
     */
    public static int getStandardWidth() {
        return STANDARD_WIDTH;
    }

    /**
     * Get indent width untuk formatting
     *
     * @return int - Indent width
     */
    public static int getIndentWidth() {
        return INDENT_WIDTH;
    }
}
