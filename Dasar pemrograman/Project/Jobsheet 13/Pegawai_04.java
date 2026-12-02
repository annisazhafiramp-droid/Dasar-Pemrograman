import java.util.Scanner;

public class Pegawai_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Jumlah Pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine(); 

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Input data pegawai dan jam kerja
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama Pegawai Ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("  Jam Kerja Hari " + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam Tidak Valid, Ulangi!");
                    }
                }
            }
            sc.nextLine(); 
        }

        // Rekap per pegawai
        System.out.println("\n--- Rekap Jam Kerja Per Pegawai ---");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " -> Total: " + totalJam 
                + " jam, Terbanyak: " + jamTerbanyak + " jam, Status: " + status);
        }

        // Rekap total per hari (kolom)
        System.out.println("\n--- Total Jam Kerja Seluruh Pegawai Per Hari ---");
        int hariTertinggi = 1;
        int maxTotalHari = -1;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari + " jam");

            if (totalHari > maxTotalHari) {
                maxTotalHari = totalHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari Dengan Total Jam Kerja Tertinggi : Hari " + hariTertinggi 
            + " (" + maxTotalHari + " jam)");

        sc.close();
    }

    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}

