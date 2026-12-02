import java.util.Scanner;

public class Internet23 {

    static double hitungRataRata(int[] hasilUji, int jumlahGagal) {
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        if (jumlahBerhasil == 0) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < hasilUji.length; i++) {
            if (hasilUji[i] != 0) {
                total += hasilUji[i];
            }
        }
        return (double) total / jumlahBerhasil;
    }

    static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] hasilUji = new int[5];
        int jumlahGagal = 0;

        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = input.nextInt();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println();
        System.out.println("Jumlah uji gagal   : " + jumlahGagal);
        System.out.println("Rata-rata berhasil : " + rataRata);
        System.out.println("Status             : " + status);

        input.close();
    }
}
