import java.util.Scanner;

public class Kafe_Percobaan2_04 {

    // PERCOBAAN 2 - BELUM MODIFIKASI
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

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

    // PERTANYAAN NO 4 (Modifikasi Tambah Parameter jamKunjung)
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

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

    // PERTANYAAN NO 5 (Pass-by-Value ubahNama)
    public static void ubahNama(String nama) {
        nama = "Tamu";
        System.out.println("Di dalam fungsi: " + nama);
    }

    public static void main(String[] args) {
        //Belum Modifikasi (Langkah 3 & 4) 
        System.out.println("=== BELUM MODIFIKASI ===");
        Menu("Andi", true);
        Menu("Budi", false);

        // Pertanyaan no 3 
        /*
        // yang perlu diperbaiki: argumen kosong & urutan tipe data terbalik (boolean, String)
        Menu();
        Menu(true, "Andi");
        */
        // yang sudah diperbaiki: jumlah dan urutan tipe data argumen sesuai parameter (String, boolean)
        Menu("Andi", true);

        // Pertanyaan no 4 (Input Scanner & Uji Budi, member, jam 15) 
        System.out.println("\n=== PERTANYAAN NO 4 ===");
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama pelanggan: ");
        String namaInput = sc.nextLine();
        System.out.print("Apakah member (y/n)? ");
        boolean isMemberInput = sc.next().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamInput = sc.nextInt();

        Menu(namaInput, isMemberInput, jamInput);

        sc.close();
    }
}
