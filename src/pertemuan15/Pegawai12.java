package pertemuan15;

import java.util.Scanner;

public class Pegawai12 {
     public static int cariJamTerbanyak(int[] jamSatuPegawai) {
        int maks = jamSatuPegawai[0];
        for (int i = 1; i < jamSatuPegawai.length; i++) {
            if (jamSatuPegawai[i] > maks) {
                maks = jamSatuPegawai[i];
            }
        }
        return maks;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nData Pegawai ke-" + (i + 1));
            System.out.print("Nama pegawai: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("Jam kerja hari " + (j + 1) + " (0-12): ");
                    int jam = sc.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== REKAP JAM KERJA PER PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJamPegawai = 0;
            for (int j = 0; j < 5; j++) {
                totalJamPegawai += jamKerja[i][j];
            }

            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJamPegawai);

            System.out.println(nama[i] + " -> Total: " + totalJamPegawai + " jam | Terbanyak: " + jamTerbanyak + " jam | Status: " + statusLembur);
        }

        System.out.println("\n=== TOTAL JAM KERJA SELURUH PEGAWAI PER HARI ===");
        int hariTertinggi = 1;
        int maksTotalHari = -1;

        for (int j = 0; j < 5; j++) {
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalPerHari + " jam");

            if (totalPerHari > maksTotalHari) {
                maksTotalHari = totalPerHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari " + hariTertinggi + " (" + maksTotalHari + " jam)");
        
        sc.close();
    }
}