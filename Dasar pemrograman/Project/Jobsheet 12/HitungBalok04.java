import java.util.Scanner;

public class HitungBalok04 {

    // PERCOBAAN 5 - BELUM MODIFIKASI (Fungsi hitungLuas & hitungVolume)
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    // PERTANYAAN NO 2 (Simulasi Fungsi LacakFungsi)
    static int kali2(int x) {
        return x * 2;
    }
    static int tambah(int a, int b) {
        return a + b;
    }
    static void cetak(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // PERTANYAAN NO 4 (Tambah Fungsi hitungLuasPermukaanBalok)
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        // Belum Modifikasi (Versi Tanpa Fungsi - Langkah 2) 
        /*
        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);
        */

        // Belum Modifikasi (Versi Dengan Fungsi - Langkah 3) & Pertanyaan no 1 
        System.out.println("=== BELUM MODIFIKASI & PERTANYAAN NO 1 ===");
        System.out.print("Masukkan panjang: ");
        p = input.nextInt();
        System.out.print("Masukkan lebar  : ");
        l = input.nextInt();
        System.out.print("Masukkan tinggi : ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);
        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        // Pertanyaan no 2  
        System.out.println("\n=== PERTANYAAN NO 2 ===");
        int a = kali2(3);
        int b = tambah(a, kali2(1));
        cetak(b);
        cetak(tambah(b, -a) + 1);

        // Pertanyaan no 3 
        System.out.println("\n=== PERTANYAAN NO 3 ===");
        int volTukar = hitungVolume(p, l, t);
        System.out.println("Volume Balok (argumen ditukar p, l, t) adalah " + volTukar);

        // Pertanyaan no 4
        System.out.println("\n=== PERTANYAAN NO 4 (3 BALOK) ===");
        for (int i = 1; i <= 3; i++) {
            System.out.println("--- Balok ke-" + i + " ---");
            System.out.print("Masukkan panjang: ");
            p = input.nextInt();
            System.out.print("Masukkan lebar  : ");
            l = input.nextInt();
            System.out.print("Masukkan tinggi : ");
            t = input.nextInt();

            int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
            vol = hitungVolume(t, p, l);

            System.out.println("Luas Permukaan Balok adalah " + luasPermukaan);
            System.out.println("Volume Balok adalah " + vol);
        }

        input.close();
    }
}