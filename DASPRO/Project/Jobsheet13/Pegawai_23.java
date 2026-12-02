import java.util.Scanner;

public class Pegawai_23 {
    static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    static String tentukanStatusLembur(int totalJamKerja) {
        if (totalJamKerja > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();
        input.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("Nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = input.nextLine();

            for (int h = 0; h < 5; h++) {
                while (true) {
                    System.out.print("Jam kerja hari " + (h + 1) + " (0-12): ");
                    int jam = input.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][h] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, Ulangi!");
                    }
                }
            }
            input.nextLine();
        }

        System.out.println();
        System.out.println("=== Rekap Tiap Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int h = 0; h < 5; h++) {
                total += jamKerja[i][h];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);

            System.out.println(nama[i] + " (baris " + i + "): total " + total
                    + ", terbanyak " + terbanyak + ", " + status);
        }

        int[] totalPerHari = new int[5];
        for (int h = 0; h < 5; h++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[h] += jamKerja[i][h];
            }
        }

        System.out.println();
        System.out.println("=== Total Jam Kerja Tiap Hari ===");
        for (int h = 0; h < 5; h++) {
            System.out.println("Hari " + (h + 1) + ": " + totalPerHari[h]);
        }

        int hariTertinggi = 0;
        for (int h = 1; h < 5; h++) {
            if (totalPerHari[h] > totalPerHari[hariTertinggi]) {
                hariTertinggi = h;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari " + (hariTertinggi + 1)
                + " (" + totalPerHari[hariTertinggi] + " jam)");

        input.close();
    }
}
