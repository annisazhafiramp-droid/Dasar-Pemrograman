import java.util.Scanner;

public class NilaiMhs_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.print("\nNama Mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis (0-100): ");
            double uts = inputNilaiValid(sc, "Nilai UTS (0-100) : ");
            double uas = inputNilaiValid(sc, "Nilai UAS (0-100) : ");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(sc, "Nilai Tugas " + i + " (0-100): ");
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Hasil %s -> Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n--- Rekap Akhir Kelas ---");
        System.out.println("Jumlah Mahasiswa   : " + jumlahMahasiswa);
        System.out.println("Jumlah Lulus       : " + jumlahLulus);
        System.out.println("Jumlah Tidak Lulus : " + jumlahTidakLulus);

        sc.close();
    }

    // validasi input nilai 0-100
    public static double inputNilaiValid(Scanner sc, String pesan) {
        double nilai;
        while (true) {
            System.out.print(pesan);
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                sc.nextLine();
                return nilai;
            } else {
                System.out.println("Nilai tidak valid (harus 0-100), ulangi!");
            }
        }
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}

