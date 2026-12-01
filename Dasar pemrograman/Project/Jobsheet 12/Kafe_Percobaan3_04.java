import java.util.Scanner;

public class Kafe_Percobaan3_04 {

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

    // PERTANYAAN NO 2b (Error Hapus Return vs Perbaikan)
    /*
    // yang perlu diperbaiki: baris 'return hargaTotal;' dihapus sehingga muncul error missing return statement
    public static int hitungTotalHarga04(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
    }
    */

    // Yang Sudah Diperbaiki Mengembalikan hargaTotal bertipe int
    public static int hitungTotalHarga04(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // PERTANYAAN NO 4 (Fungsi hitungDiskon)
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskonPromo = 0;
        if (kodePromo.equals("DISKON50")) {
            diskonPromo = (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskonPromo = (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        int diskonMember = 0;
        if (isMember) {
            diskonMember = (total * 10) / 100;
        }

        return diskonPromo + diskonMember;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isMember = true;
        Menu("Andi", isMember);

        // PERCOBAAN 3 - BELUM MODIFIKASI & PERTANYAAN NO 2a & NO 3 (Error)
        /*
        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt(); // yang perlu diperbaiki (No 3): jika diisi 7 atau 0 -> ArrayIndexOutOfBoundsException
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        // Pertanyaan no 2a: dipanggil tanpa disimpan ke variabel (tidak error, nilai terbuang)
        hitungTotalHarga04(pilihanMenu, banyakItem);

        // Belum modifikasi:
        int totalBayar = hitungTotalHarga04(pilihanMenu, banyakItem);
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
        */

        // PERTANYAAN NO 3a, 3b & NO 4 (Sudah Diperbaiki & Final)
        int totalKeseluruhan = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalKeseluruhan += hitungTotalHarga04(pilihanMenu, banyakItem);
            }

            System.out.print("Apakah ingin memesan menu lain? (y/n): ");
            lanjut = sc.next();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.next();

        int besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalAkhir = totalKeseluruhan - besarDiskon;

        System.out.println("Total harga        : Rp" + totalKeseluruhan);
        System.out.println("Besar diskon       : Rp" + besarDiskon);
        System.out.println("Total yang dibayar : Rp" + totalAkhir);

        sc.close();
    }
}

    

