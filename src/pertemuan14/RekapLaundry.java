package pertemuan14;

import java.util.Scanner;

public class RekapLaundry {
 static Scanner sc = new Scanner(System.in);

    static String[] namaLayanan;
    static int[] hargaPerKg;
    static int jumlahHari;

    static void inputLayanan() {
        System.out.print("Masukkan jumlah layanan : ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari    : ");
        jumlahHari = sc.nextInt();
        sc.nextLine(); 

        namaLayanan = new String[jumlahLayanan];
        hargaPerKg = new int[jumlahLayanan];
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + "   : ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + namaLayanan[i] + " : ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    static int[][] inputData() {
        int[][] data = new int[namaLayanan.length][jumlahHari];
        for (int i = 0; i < namaLayanan.length; i++) {
            System.out.println("Input berat cucian layanan " + namaLayanan[i] + ":");
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
        return data;
    }

    static void tampilTabel(int[][] data) {
        System.out.println("\n================ REKAP BERAT CUCIAN (kg) ================");
        System.out.printf("%-14s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-6s", "H-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s Rp%-8d", namaLayanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-6d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("=========================================================");
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + namaLayanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalMax) {
                totalMax = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(int[][] data) {
        long totalPendapatan = 0;
        System.out.println("\n---------- PENDAPATAN PER LAYANAN ----------");
        for (int i = 0; i < data.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatan = (long) totalKg * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-14s : %4d kg x Rp%-6d = Rp%,d%n",
                    namaLayanan[i], totalKg, hargaPerKg[i], pendapatan);
        }
        System.out.println("--------------------------------------------");
        System.out.printf("Total pendapatan %d hari : Rp%,d%n", jumlahHari, totalPendapatan);
    }

    public static void main(String[] args) {
        inputLayanan();
        int[][] data = inputData();
        tampilTabel(data);

        System.out.println("\n---------- TOTAL BERAT PER LAYANAN ----------");
        for (int i = 0; i < data.length; i++) {
            System.out.println(namaLayanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        System.out.println();
        tampilLayananTertinggi(data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: Hari ke-" + (idxHari + 1));

        tampilPendapatan(data);
        sc.close();
    }
}
