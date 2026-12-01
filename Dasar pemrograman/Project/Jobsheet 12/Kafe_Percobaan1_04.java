public class Kafe_Percobaan1_04 {

    // PERCOBAAN 1 - BELUM MODIFIKASI

   /*
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    */
    // PERTANYAAN NO 1 (Fungsi Non-Void Tanpa Parameter)
    public static int jumlahMenu() {
        return 6;
    }
    // PERTANYAAN NO 3 (Error dan Perbaikan)
    /*
    // yang perlu diperbaiki: menghapus kata kunci 'static' menyebabkan error saat dipanggil dari main
    public void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
    */
    public static void main(String[] args) {
        // Belum Modifikasi Percobaan 1
        // Menu();

        // Pertanyaan no 1 
        System.out.println("Jumlah menu tersedia: " + jumlahMenu());

        // Pertanyaan no 2 (Memanggil Menu() sebanyak 3 kali) 
        Menu();
        Menu();

        //  Pertanyaan no 3 
        // yang perlu diperbaiki: jika Menu() non-static dipanggil di sini -> non-static method Menu() cannot be referenced from a static context
        // yang sudah diperbaiki: kata kunci 'static' dikembalikan pada deklarasi Menu() di bawah
    }

    // PERTANYAAN NO 4 (Posisi Menu() Dipindah ke Bawah main)
    // ==========================================
    // yang sudah diperbaiki: tetap menggunakan 'static' dan posisinya di bawah main tetap berjalan normal
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
}
