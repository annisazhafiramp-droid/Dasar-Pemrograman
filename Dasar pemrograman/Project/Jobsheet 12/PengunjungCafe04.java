public class PengunjungCafe04 {

    // PERCOBAAN 4 - BELUM MODIFIKASI & PERTANYAAN NO 2a (for-each)
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        // Belum modifikasi (for biasa):
        // for (int i = 0; i < namaPengunjung.length; i++) {
        //     System.out.println("- " + namaPengunjung[i]);
        // }

        // Pertanyaan no 2a (for-each):
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // PERTANYAAN NO 3 (Error Posisi Varargs vs Perbaikan)
    /*
    // Yang Perlu Diperbaiki (3a): Varargs tidak berada di posisi paling akhir
    static void daftarPengunjung(String... namaPengunjung, int nomorMeja) { }

    // Yang Perlu Diperbaiki (3b): Terdapat lebih dari satu parameter varargs
    static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) { }
    */

    // Yang Sudah Diperbaiki (Pertanyaan no 3): hanya 1 varargs dan posisinya di paling akhir
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    // PERTANYAAN NO 4 (Fungsi Varargs hitungTotalBelanja)
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        // Belum Modifikasi (Langkah 3 & 5) 
        System.out.println("=== BELUM MODIFIKASI ===");
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        // Pertanyaan no 1 
        System.out.println("\n=== PERTANYAAN NO 1 ===");
        daftarPengunjung();

        // Pertanyaan no 2b (Mengirim array ke varargs) 
        System.out.println("\n=== PERTANYAAN NO 2b ===");
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);

        // Pertanyaan no 3 (Dengan nomorMeja) 
        System.out.println("\n=== PERTANYAAN NO 3 ===");
        daftarPengunjung(5, "Ali", "Budi", "Citra");

        // Pertanyaan no 4
        System.out.println("Total 1 item: Rp" + hitungTotalBelanja(15000));
        System.out.println("Total 3 item: Rp" + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total 5 item: Rp" + hitungTotalBelanja(15000, 20000, 12000, 10000, 18000));
    }
}
