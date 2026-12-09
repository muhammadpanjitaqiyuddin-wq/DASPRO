import java.util.Scanner;

public class Tugas2 {
    static double diskonRekursif(double harga, int tahap, int jumlahTahap) {
        if (tahap > jumlahTahap) {
            return harga;
        }

        double hargaBaru = harga * 0.90;

        System.out.printf(
                "Harga setelah diskon tahap %d: Rp%.2f%n",
                tahap, hargaBaru
        );

        return diskonRekursif(
                hargaBaru, tahap + 1, jumlahTahap
        );
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double hargaAwal;
        int jumlahTahap;

        System.out.print("Masukkan Harga Awal : ");
        hargaAwal = sc.nextDouble();

        System.out.print("Masukkan Jumlah Tahapan Diskon: ");
        jumlahTahap = sc.nextInt();

        if (hargaAwal < 0 || jumlahTahap < 0) {
            System.out.println("Input tidak boleh negatif.");
        } else {

            System.out.println();

            double hargaAkhir = diskonRekursif(
                    hargaAwal, 1, jumlahTahap
            );

            System.out.printf(
                    "%nHarga akhir: Rp%.2f%n",
                    hargaAkhir
            );
        }
    }
}
